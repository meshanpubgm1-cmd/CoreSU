# CoreSU

A customized Android kernel manager built on the SukiSU-Nova / KernelSU architecture featuring a **Bubble Glass** UI, custom anime branding, and hardened root-hiding defaults.

## Features
- **Bubble Glass UI**: Frosted translucent cards with iridescent specular rims, spring-animated pill quick-menu buttons, and floating liquid-glass bottom navigation.
- **Stealth & Anti-Detection**: Rebranded package (`com.coresu.manager`) and native library (`libcoresu.so`), randomized release build support via `manager/randomizer`, and automatic first-launch stealth defaults (`Kernel Umount`, `Mount Hide`, `SELinux Hide`, `AVC Spoof`).
- **Full KernelSU / SukiSU Feature Set**: Module manager, Superuser profiles, KPM support, SuSFS integration, and kernel flashing.

## Building the Manager
```bash
cd manager
ANDROID_HOME=/opt/android-sdk ./gradlew assembleDebug
```
