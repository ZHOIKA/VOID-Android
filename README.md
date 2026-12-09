# VOID-Android

<p align="center">
  <strong>VOID</strong><br>
  <em>Minecraft Bedrock network research and Android proxy project</em>
</p>

VOID-Android is an independent community fork of [ProtoHax-Android](https://github.com/hax0r31337/ProtoHax-Android). It preserves the upstream Android implementation as its starting point while developing a distinct project identity and a roadmap focused on reliability, maintainability, protocol compatibility, and a redesigned Android experience.

> **Project status:** Early fork. The upstream networking implementation is being studied before functional changes are made. Features and compatibility claims will be documented only after they are implemented and tested.

## Project goals

- Preserve and understand the existing Android VPN and relay architecture.
- Improve connection lifecycle handling, diagnostics, and error reporting.
- Investigate RakNet and Minecraft Bedrock protocol compatibility.
- Improve application selection and connection-state visibility.
- Refresh the Android interface under the VOID identity.
- Keep changes incremental, reviewable, and testable.

## Repository layout

- **VOID-Android** — Android application, VPN integration, and user interface.
- **VOID-Core** — planned home for core relay changes, coordinated with the Android application.

## Build notes

This repository currently retains the upstream dependency arrangement. The Android app depends on the ProtoHax core artifact and the libmitm RakNet networking library. Build prerequisites and dependency availability must be verified before expecting a clean build.

1. Clone this repository.
2. Open it in Android Studio.
3. Ensure the required Maven dependencies are available.
4. Run `./gradlew app:assembleDebug`.

No build or runtime compatibility is guaranteed until CI and device tests are added.

## Upstream and attribution

VOID-Android is derived from [hax0r31337/ProtoHax-Android](https://github.com/hax0r31337/ProtoHax-Android) and uses the upstream [ProtoHax](https://github.com/hax0r31337/ProtoHax) project as its foundation.

This fork retains the upstream history and applicable copyright notices. Original authorship remains attributed to the upstream contributors. VOID-specific changes will be documented in commits and release notes.

## License

The upstream project is distributed under **GNU General Public License v3.0 (GPL-3.0)**. This fork continues under GPL-3.0. See [LICENSE](LICENSE) and the GPL terms before redistributing modified builds.

## Disclaimer

VOID is an independent community project and is not affiliated with, endorsed by, or associated with Mojang or Microsoft. Use it only where permitted and respect server rules and applicable terms of service.
