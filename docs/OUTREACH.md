# Outreach kit — RC-link writeup as a portfolio piece

Companion to [`WRITEUP.md`](WRITEUP.md). The writeup is the *proof*; this is the
*delivery*. The goal of everything here is to **route around HR** and land the
technical writeup in front of a person who can read it — a security, autonomy, or
counter-UAS engineering lead — not a keyword filter.

---

## 1. Who to send it to

Not recruiters. Not the careers page. Find the human who owns the relevant surface and
message them directly.

- **Defense drone makers** — Red Cat, Skydio, Anduril, Shield AI, Teledyne FLIR.
- **Counter-UAS / drone security** — Dedrone, D-Fend, DroneShield.
- **Titles to search on LinkedIn** — "Security Engineer" / "RF Engineer" / "Firmware
  Security" / "Autonomy" / "Red Team" + the company. Also anyone with "counter-UAS,"
  "SIGINT," or "embedded security" in their headline.
- **The tell you found the right person:** their own posts mention drone security,
  NDAA/Blue UAS, Chinese-drone supply-chain risk, or RF. Those people already care
  about exactly what you did.

Send to 2–3 people per company. One will forward it internally, which is worth more
than any application.

---

## 2. The message (short version — LinkedIn DM / cold email)

> **Subject:** RC-link reverse-engineering — flew a GPS drone off a scratch-built radio
>
> Hi [Name] — I saw you work on [their area] at [Company]. I do embedded/RF reverse
> engineering on my own bench, and I just finished a project I think overlaps with what
> your team cares about.
>
> I reverse-engineered the 2.4 GHz control link of a popular consumer GPS drone (a
> Chinese-ODM Holy Stone / SYMA platform) down to the physical layer — tapped the
> remote's radio SPI bus, rederived the framing, arm gating, and mode control with no
> protocol reference, then rebuilt the whole link on an ESP32 + nRF24. End result: a
> cold-start bind and full flight **with the factory remote powered off and never
> touched.** All on hardware I own, props-off, disclosure-framed.
>
> Short writeup here: [link]. If this is the kind of thing your team runs into, I'd love
> 15 minutes.
>
> — John Brodowski

**Why it works:** it's under 150 words, leads with the result not the resume, names one
concrete artifact, and self-selects — an engineer who doesn't care won't reply, and
that's fine. No "I'm passionate about drones," no buzzwords.

---

## 3. The translation layer (attach or paste when they engage)

Engineers hire on capability, but they still have to justify the req internally. Hand
them the mapping so they don't have to do it:

| What I did on the bench | What it means for a drone/defense team |
|---|---|
| Tapped a live SPI/I²C bus non-invasively, found the right line by activity scan | Hardware bring-up, board-level fault isolation, non-destructive instrumentation |
| Derived an undocumented RF frame from raw traffic | Protocol reverse engineering / SIGINT-style unknown-signal analysis |
| Characterized arm authority, mode gating, frequency hopping | Understanding *where control lives* in a UAS — the core counter-UAS question |
| Rebuilt the link on ESP32 + nRF24, cold-start bind | RF emulation, embedded firmware, from-scratch transmitter implementation |
| Rooted the airframe, mapped firmware & service ports (prior work) | Embedded Linux security, attack-surface mapping, supply-chain risk assessment |
| Built desktop tooling to drive it end-to-end (C# RE Studio) | Turned research into a repeatable tool — not a one-off, a capability |
| Documented it honestly with owned-hardware safety framing (optional public summary can omit exact constants) | Responsible disclosure judgment — the thing that makes you *safe* to hire |

The one-line pitch under the table: **"I can take an adversary or competitor airframe
and tell you exactly how it's controlled, where it's weak, and how to defend or defeat
it — starting from nothing but the hardware."**

---

## 4. Before you send anything — a 3-item safety pass

1. **US-person / ITAR.** Defense work is largely US-person-only and some needs a
   clearance. If that's you, you're clear to start; if a specific role needs a clearance
   you don't hold, treat it as a timeline, not a rejection.
2. **Choose your disclosure level for public outreach.** *This repository* holds the
   complete, unredacted protocol/binding/hopping documentation for owned-hardware research;
   if sharing externally (DMs, blog, talk), decide whether to link a public summary that
   keeps the *security research on owned hardware* framing.
3. **Don't name a live target you don't own.** "A consumer GPS drone I own" is the right
   level of specificity for outreach.

---

## 5. Amplify (optional, higher-leverage than more DMs)

- **Publish the writeup** somewhere linkable — a personal blog, GitHub Pages, or Medium.
  A URL you control beats a PDF attachment and can't be HR-filtered.
- **Give a short talk** — a local hardware/drone-security meetup, a DEF CON village
  (Aerospace/RF/Hardware Hacking), or a lightning talk. A talk is a credential a
  recruiter can't screen out, and hiring managers already watch those rooms.
- **One good post** on LinkedIn/X linking the writeup, tagged to the drone-security
  conversation, does more reach than 20 cold DMs — and the DMs land better once there's
  a public artifact behind your name.
