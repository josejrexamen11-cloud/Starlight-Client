<H1 align="center">Starlight Client</H1>

<p align="center">
  <b>A performance-focused Minecraft: Java Edition client for Android.</b>
</p>

---

## About

Starlight Client is a fast, lightweight Minecraft: Java Edition client for Android, built to get the most out of your device. It is forked from [Hyper Launcher](https://github.com/HyperLauncher/HyperLauncher), which was forked from [MojoLauncher](https://github.com/MojoLauncher/MojoLauncher) and ultimately based on [PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher).

Starlight is designed for:
- Smooth, high-FPS Minecraft Java gameplay on mobile
- Low memory and CPU overhead
- Tuned renderers and Java runtimes for each device
- Painless modpack handling

---

## Features

- Launch Minecraft versions from `rd-132211` to the latest snapshots
- Fabric, Forge, NeoForge and Quilt support
- Modpack import (`.mrpack` / CurseForge zip)
- Instance management
- Custom Java runtime support
- Renderer selection
- Performance tuning options
- Mobile Glues plugin support

---

## Supported Mod Loaders

- Fabric
- Forge
- NeoForge
- Quilt
- OptiFine

---

## Building

Build the client (required components are downloaded automatically):

```bash
./gradlew :app_pojavlauncher:assembleDebug
```

> Replace `./gradlew` with `.\gradlew.bat` on Windows.

---

## Roadmap

- [x] Instance system
- [x] Out-of-the-box 1.21.5 support
- [x] mrpack/CurseForge zip import
- [ ] Performance profiles (battery, balanced, max FPS)
- [ ] Frame pacing and render-thread tuning
- [ ] Memory usage reporting and auto-tuning
- [ ] Modern Material 3 interface
- [ ] Mod manager
- [ ] Better controller support

---

## Known Issues

- Some physical mice may have very slow mouse speed
- On Holy GL4ES, large texture atlases may be distorted
- See the bug tracker for more

---

## License

See [LICENSE](LICENSE).

---

## Credits

Starlight Client builds on the work of the Hyper Launcher, MojoLauncher and PojavLauncher teams, and on the third-party components they use.
