<#
  build_sidecar.ps1 — Cross-compile npu_api_sidecar.c for the HS175D RV1109
  using the repo's local Zig 0.13.0 toolchain (arm-linux-gnueabihf.2.28).

  Everything pushed to the drone lands ONLY in /tmp/npu/ (RAM tmpfs).
  Never touches flash, rootfs, /netPrivate, or Wi-Fi config.

  Usage:
      powershell -ExecutionPolicy Bypass -File tools\npu_api_bridge\build_sidecar.ps1
      powershell -ExecutionPolicy Bypass -File tools\npu_api_bridge\build_sidecar.ps1 -Push -DroneIp 192.168.100.1
#>
param(
    [switch]$Push,
    [string]$DroneIp = "192.168.100.1",
    [string]$Glibc   = "2.28"
)

$ErrorActionPreference = "Stop"
$bridgeDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$repoRoot  = Split-Path -Parent (Split-Path -Parent $bridgeDir)
$zigExe    = Join-Path $repoRoot "tools\zig\zig.exe"
$adbExe    = Join-Path $repoRoot "adb-platform-tools\adb.exe"
$srcFile   = Join-Path $bridgeDir "npu_api_sidecar.c"
$outFile   = Join-Path $bridgeDir "npu_api_sidecar"
$deploySh  = Join-Path $bridgeDir "deploy_sidecar.sh"

if (-not (Test-Path $zigExe)) { throw "Zig not found at $zigExe" }

$target = "arm-linux-musleabihf"
$env:ZIG_GLOBAL_CACHE_DIR = Join-Path $bridgeDir ".zig-global-cache"
$env:ZIG_LOCAL_CACHE_DIR  = Join-Path $bridgeDir ".zig-local-cache"
Write-Host "Compiling npu_api_sidecar.c -> npu_api_sidecar ($target, cortex-a7, static)" -ForegroundColor Cyan
& $zigExe cc -target $target -mcpu=cortex_a7 -static -O2 -s -Wall -Wextra -o $outFile $srcFile -lm
if ($LASTEXITCODE -ne 0) { throw "Zig compile failed (exit $LASTEXITCODE)" }

$size = (Get-Item $outFile).Length
Write-Host "Built: $outFile ($size bytes)" -ForegroundColor Green

if ($Push) {
    if (-not (Test-Path $adbExe)) { throw "adb not found at $adbExe" }
    Write-Host "Connecting to ${DroneIp}:5555..." -ForegroundColor Cyan
    & $adbExe connect "${DroneIp}:5555"
    & $adbExe -s "${DroneIp}:5555" shell "mkdir -p /tmp/npu"
    & $adbExe -s "${DroneIp}:5555" push $outFile "/tmp/npu/npu_api_sidecar"
    & $adbExe -s "${DroneIp}:5555" push $deploySh "/tmp/npu/deploy_sidecar.sh"
    & $adbExe -s "${DroneIp}:5555" shell "chmod +x /tmp/npu/npu_api_sidecar /tmp/npu/deploy_sidecar.sh"
    Write-Host "Pushed to /tmp/npu/ (RAM only — flash untouched)." -ForegroundColor Green
}
