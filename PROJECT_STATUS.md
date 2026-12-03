# Project status — FastClicker OLA

## Confirmed source-export facts

- The supplied archive is a JADX export containing `sources/` and `resources/`.
- The decoded manifest identifies the original package as `com.fastclicker`.
- The manifest reports `minSdkVersion=24`, `targetSdkVersion=35`, and `compileSdkVersion=35`.
- No `settings.gradle`, `build.gradle`, Gradle wrapper, or original dependency lock/configuration files were present in the supplied archive.
- Some decompiled methods may be incomplete or contain decompiler-generated exceptions; the export must not be treated as a guaranteed compilable source tree.

## Requested changes (not yet implemented)

- New app label: `FastClicker OLA`
- New application ID: `com.fastclicker.OLA`
- Remove login and subscription/plan enforcement.
- Remove unnecessary remote-server dependencies.
- Keep local settings and user-configurable preferences.

## Safety and validation checklist

- [ ] Reconstruct a clean Android Studio Gradle project.
- [ ] Review each network endpoint and classify whether it is login, plan validation, update, analytics, or required app functionality.
- [ ] Remove only confirmed login/plan/server gates; retain local preference storage.
- [ ] Check manifest permissions and exported components for necessity.
- [ ] Confirm all third-party libraries and native `.so` files have compatible licenses and ABI coverage.
- [ ] Compile successfully with a documented JDK/Android Gradle Plugin/SDK setup.
- [ ] Test on a spare/test device before daily use.
