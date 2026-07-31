# 01 — RPC Transport Layer

Files: [`AirSim/MsgpackRpcClient.cs`](../../AirSim/MsgpackRpcClient.cs) (161 lines), [`AirSim/AirSimMultirotorClient.cs`](../../AirSim/AirSimMultirotorClient.cs) (483 lines)

This is the bottom of the stack: everything else in the AirSim integration (telemetry, video, camera control, flight commands, scene manipulation) ultimately goes through these two files. There is no official C#/.NET client for AirSim, so both were built by hand against AirSim's own C++ source (rpclib + `RpcLibClientBase`/`MultirotorRpcLibClient`/`MultirotorRpcLibAdaptors.hpp`), not against any documentation.

## Why it exists / the protocol

AirSim's `RpcLibServerBase` is built directly on [rpclib](https://github.com/rpclib/rpclib), which speaks the standard **msgpack-rpc** wire format:

```
request  = [0, msgid, method, params[]]
response = [1, msgid, error, result]
```

Every AirSim struct (`Pose`, `Vector3r`, `Quaternionr`, `MultirotorState`, `ImageRequest`, ...) is declared with `MSGPACK_DEFINE_MAP` in the C++ source, meaning it (de)serializes as a **string-keyed map**, not a positional array. That's why every request builder below writes `WriteMapHeader` + explicit `"x_val"`/`"y_val"`/... keys instead of a flat tuple — field order never matters, and decoding pulls fields out of a `Dictionary<object,object>` rather than a fixed schema.

## `MsgpackRpcClient` — the wire protocol, no AirSim knowledge

Generic msgpack-rpc client. Knows nothing about drones, cameras, or AirSim method names — just how to open a socket, frame a request, and pull one matching response back out.

| Member | What it does |
|---|---|
| `Connect(host, port=41451, timeoutMs=3000)` | Opens a `TcpClient`, waits up to `timeoutMs` for the connect to complete (`ConnectAsync(...).Wait(...)`), then sets a 5s read/write timeout on the stream. Throws `TimeoutException` on a hung connect. |
| `Disconnect()` | Disposes the stream/socket defensively (`try/catch` around each), resets the byte accumulator. |
| `Connected` | `_tcp?.Connected == true`. |
| `Call(method, writeParams, timeoutMs=5000)` | The one entry point every RPC method funnels through. Serializes `[0, msgid, method, <caller's params>]`, writes it to the socket, blocks for the matching response, returns the decoded result (`bool`/`long`/`double`/`string`/`object[]`/`IDictionary<object,object>`/`null`). Throws `AirSimRpcException` if the server's error slot is non-nil. |
| `ReadResponse(expectedMsgId)` | Loop: try to peel one complete frame out of the accumulator buffer; if there isn't one yet, block on `_stream.Read` and append more bytes. Discards (via `continue`) any frame whose `msgId` doesn't match — shouldn't happen since calls are serialized, but won't hang if it does. |
| `TryTakeFrame(...)` | Uses a throwaway `MessagePackReader.Skip()` first just to find out how many bytes one complete msgpack value occupies (catches `EndOfStreamException` to mean "not enough bytes yet, keep reading"), then does the real decode into `(msgId, error, result)` and slides the leftover bytes down to the front of `_acc`. |
| `Describe(error)` | Turns whatever error shape rpclib sent (string, or a map) into a readable exception message. |

**Concurrency model:** one call in flight at a time, enforced by `_callLock` (a `SemaphoreSlim(1,1)`). This is a control-panel client talking to a single sim instance, not a high-throughput binding — a fully serialized request/response cycle keeps the framing code simple (never has to demultiplex interleaved responses).

**The one non-obvious gotcha already flagged in the code:** `WriteParamsAction` is a `delegate void (ref MessagePackWriter writer)`, not a plain `Action<MessagePackWriter>` — `MessagePackWriter` is a mutable **struct**, so passing it by value into a plain delegate would silently hand every caller a throwaway copy; none of its writes would actually reach the buffer, and AirSim's server would hang waiting for a request body that claimed N params but never sent them.

**Timeouts:** the default is 5s, but several `AirSimMultirotorClient` calls (`Takeoff`, `Land`) override it — see below, because those RPCs block server-side for the real maneuver duration, not just network latency.

## `AirSimMultirotorClient` — every AirSim call this app actually uses

Wraps one `MsgpackRpcClient` (`_rpc`) and exposes strongly-typed methods matching AirSim's multirotor RPC surface. `VehicleName = ""` throughout — AirSim's default/only vehicle. Default port 41451.

### `AirSimTelemetry` (record struct)
`(X, Y, Z, RollDeg, PitchDeg, YawDeg, LandedState, VxMps, VyMps, VzMps, Lat=0, Lon=0, GpsAltM=0)`. Position is the sim's local **NED** frame in metres (+Z is DOWN). `LandedState`: 0=Landed, 1=Flying. `Lat/Lon/GpsAltM` are only populated by `GetMultirotorState` (see below) — they're 0 from `GetGroundTruthKinematics`, which carries no GPS at all.

### Connection / lifecycle
- `Connect(host, port=41451)` / `Disconnect()` / `Connected` — thin pass-through to `_rpc`.
- `Ping()` → `bool`.
- `EnableApiControl(bool)` — must be true before any programmatic flight command works.
- `ArmDisarm(bool)` → `bool`.
- `Reset()` — resets the whole sim.

### Flight
- `Takeoff(timeoutSec=20f)` / `Land(timeoutSec=20f)` — **both override the client's read timeout** to `timeoutSec*1000 + 5000` ms, because AirSim blocks server-side for up to `timeoutSec` doing the actual maneuver (especially `Land`, whose controlled descent routinely takes longer than the default 5s timeout) — without the override, a real, in-progress, correctly-behaving landing gets cut off client-side.
- `Hover()` — holds position.
- `MoveByStick(vx, vy, vz, yawRateDeg, durationSec=0.02f)` — **the one AirSimPanel's live sticks actually call every tick.** Body-frame velocity (`vx`=forward, `vy`=right, `vz`=down, m/s; `yawRateDeg`=deg/s) via `moveByVelocityBodyFrame`. The doc comment explains a real design decision worth remembering: an *earlier* version used `moveByRollPitchYawrateThrottle` (raw tilt angle + open-loop thrust), which has no velocity feedback — centering the stick only zeroed *acceleration*, so any speed already built up just kept coasting, which felt backwards versus the real drone. `moveByVelocityBodyFrame` drives AirSim's actual velocity-hold controller, so commanding 0 actively brakes and holds. Must be called at least every 60ms while airborne (AirSim's `api_goal_timeout`), or `simple_flight` force-holds position until it's fed again. `durationSec` is **not just a hint** — the RPC blocks server-side for the full duration, so round-trip latency is effectively ≥ `durationSec` (0.02s is the measured practical floor).
- `MoveByRC(roll, pitch, throttle, yaw)` — RC pass-through. Only has any effect while API control is **off** (per AirSim's `simple_flight` firmware, `has_api_control_` gates whether RC input reaches the flight goal at all). Kept for completeness/HITL testing; **not** used by AirSimPanel's own sticks (which use `MoveByStick` instead, precisely because API control is on).

### Telemetry
- `GetGroundTruthKinematics()` — `simGetGroundTruthKinematics`: exact sim state, no estimator noise, no GPS, cheapest call (no collision/rc_data payload).
- `GetMultirotorState()` — `getMultirotorState`: adds `landed_state` and (when present) `gps_location` (lat/lon/altitude) over the ground-truth call, at the cost of a larger response. Both decode the same way: pull `position`/`orientation`/`linear_velocity` maps out, convert the quaternion via `QuatToEulerDeg`.

### Camera
- `SimSetCameraPose(cameraName, x, y, z, pitchRad, rollRad, yawRad, external=false)` — `simSetCameraPose`. **Critical semantic distinction, documented directly in AirSim's C++ (the param is literally named `relative_pose`):** with `external=false` (camera `"0"`, the vehicle's onboard camera), the pose is **relative to the vehicle body** — set once, it rides along automatically as the vehicle moves, no per-frame repose needed. With `external=true` (AirSim's standalone `ExternalCamera` level actor, the one `ViewMode="Manual"` displays), the same call sets a pose that is **world-absolute** — because that actor isn't attached to the vehicle at all, "relative to nothing" collapses to absolute. To make an external camera track the vehicle, the caller must recompute and resend this every tick (see AirSimPanel's camera-tracking loop).
- `SimGetCameraInfo(cameraName="0", external=false)` — `simGetCameraInfo`. Reads back AirSim's own reported camera pose (position + orientation, same relative-to-body convention for a non-external camera) and current FOV. **This is the exact diagnostic used on 2026-07-30 to chase the "camera pivot vs vehicle centre" bug** (see [04-airsimpanel.md](04-airsimpanel.md) and the memory file `airsim-vision-point-cloud.md`) — comparing this against the app's own assumed `CameraOffsetX`/`CameraOffsetZ` constants. Verdict from that investigation: tilt/FOV always matched to ~1e-6, but the reported *position* was wildly implausible as a body-relative mount offset (~1.55m vertical) — meaning this RPC's position is **not** safely usable as a body-origin-relative calibration source; don't feed it back into `CameraOffsetX/Z` without first understanding that frame mismatch.
- `SimSetCameraFov(cameraName, fovDegrees, external=false)` — true optical zoom (narrower FOV = more zoomed in), not a physical dolly. AirSim's default FOV is 90°.
- `SimGetImage(cameraName="0", external=false)` — one PNG-compressed frame via `simGetImage` (`ImageType.Scene=0`). **One-shot capture, not a stream** — AirSim's API has no dedicated video-streaming protocol for external/chase views, so polling this in a loop is the only option and behaves more like a slideshow (single-digit to low-teens FPS) than smooth video. 3s timeout.
- `SimGetImageRaw(cameraName="0", external=false)` — `simGetImages` (plural) with `compress=false`: raw uncompressed BGR24 pixels, skipping PNG encode/decode entirely (bigger transfer, irrelevant on localhost). Returns `(Pixels, Width, Height)`, empty on any failure. Uses map-of-fields writes for the nested `ImageRequest` (also `MSGPACK_DEFINE_MAP` on the C++ side).

### Environment / scene
- `SimSetWind(vx, vy, vz)` — world-frame NED m/s, applied to every vehicle, persists until set again (so AirSimPanel re-sends it on every connect rather than assuming it survives a sim reset).
- `SimRunConsoleCommand(command)` — forwards straight to Unreal's console (`simRunConsoleCommand`). Used for `"DisableAllScreenMessages"` to hide AirSim's own on-screen debug text, relevant once window-capture (rather than `simGetImage`) is the video source, since window capture shows the whole window warts-and-all.
- `SimListSceneObjects(nameRegex=".*")` — `simListSceneObjects`: names of every level actor matching a server-side `std::regex`. The discovery step before `SimDestroyObject`/`SimSpawnObject` — you can't cull what you can't name. Empty on any failure.
- `SimListAssets()` — `simListAssets`: names of spawnable mesh/blueprint assets cooked into the build. **Colosseum/newer-AirSim only** — older servers return empty, meaning spawning is limited to asset names already known to exist in the environment.
- `SimDestroyObject(objectName)` → `bool`. Note: some environment actors are engine-managed and may respawn or refuse destruction regardless of the return value — a follow-up `SimListSceneObjects` call is the real ground truth.
- `SimSpawnObject(objectName, assetName, x, y, z, scale=1f, physicsEnabled=false, isBlueprint=false)` → the actual server-assigned name (may differ from `objectName` if it collided), or `""` on failure. Physics off by default so it sits where placed.
- `SimSetVehiclePose(x, y, z, yawRad, ignoreCollision=true)` — `simSetVehiclePose`: **instant teleport**, not a flight — used for "jump to saved location." `ignoreCollision` keeps the teleport from being rejected if the destination overlaps geometry.
- `SimGetObjectPose(objectName)` → `(X, Y, Z)?` — ground-truth NED position of a named level actor. AirSim returns all-NaN when the object doesn't exist, which this maps to `null`. **This is a sim-only testing oracle** used to score the vision pipeline's estimated object positions against reality — see `QueryGroundTruth`/Scene Manager's "Use as target" in [04-airsimpanel.md](04-airsimpanel.md) and the explicit "sim ground truth ≠ production" warning in the `airsim-vision-point-cloud` memory: a real drone has no equivalent oracle, so nothing in the deployable vision pipeline may depend on this existing.

### Internal helpers (private/static)
- `WritePose(ref w, x, y, z, pitchRad, rollRad, yawRad)` — writes the `{position:{x_val,y_val,z_val}, orientation:{w_val,x_val,y_val,z_val}}` map shape shared by every pose-taking call, converting Euler → quaternion via `EulerToQuat` first.
- `EulerToQuat(roll, pitch, yaw)` — standard aerospace 3-2-1 Euler→quaternion conversion.
- `QuatToEulerDeg(w, x, y, z)` — inverse: quaternion → (rollDeg, pitchDeg, yawDeg), used by every telemetry/camera-info decode. Same maths later duplicated (independently) inside `CameraModel.Build`'s own DCM construction — see [02-geometry-camera.md](02-geometry-camera.md).
- `AsMap(o)` — casts an RPC result to `IDictionary<object,object>` or throws `AirSimRpcException` with the actual runtime type, so a shape mismatch fails loud instead of a confusing `NullReferenceException` three lines later.
- `ToDouble(o)` — `Convert.ToDouble` (msgpack numeric results can come back as several different boxed numeric types depending on the exact value).

## How this connects to the rest of the app

`AirSimPanel.cs` owns exactly two `AirSimMultirotorClient` instances (`_client` for flight/telemetry, `_videoClient` for camera/image calls — kept separate so a slow/blocking image RPC never stalls the control loop's `MoveByStick` cadence). Every other file in the AirSim integration (camera geometry, vision pipeline, point cloud, line/wireframe lift, world model, orbit/line-pass autonomy) consumes telemetry (`AirSimTelemetry`) and imagery that ultimately came from these two classes — nothing else in the codebase talks to AirSim's TCP port directly.
