# Farm labour attendance (Android, Kotlin)

Watches the live camera at the packing shed and reports one decision per worker per cooldown window.

## Decisions

**Everything runs on the device.** Records seasonal workers at a packing shed so payroll matches who actually turned up. A phone at the packing shed should keep working when the network does not, and biometric images should not travel for a simple check.

**Liveness before the match.** A spoof should never get a similarity score to argue about.

**One thing per project.** A CameraX `ImageAnalysis` analyzer throttles frames, converts each with `CameraFrameUtils.fromImageProxy`, and runs `FaceGallery.identify` on the engine worker with liveness on. A per-person cooldown stops one person triggering a stream of decisions.

**Thresholds live in one file.** `Policy.kt`, because the right numbers depend on your cameras: 0.78 for matching and 0.50 for liveness are where I started.

**Connectivity is poor and the handset is shared. Everything here is built to work offline.**

## Setup

1. Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
2. Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
3. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
4. Use a physical device; liveness needs a real camera.
5. Grant the camera permission and stand in front of the phone. The banner changes when someone is recognised.

## Credit and related

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

If a face check is only one step in your onboarding (ID scan, liveness, then match), the [idv-agent](https://github.com/faceonlive/idv-agent) repo chains those together on the server side.
