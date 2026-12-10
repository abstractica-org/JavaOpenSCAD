# JavaOpenSCAD

JavaOpenSCAD is a Java layer over OpenSCAD, the free 3D modeller: Java code describes a shape (primitives, extrusions, booleans, transforms, text), the library writes it out as an OpenSCAD script, and on request runs OpenSCAD to render it to STL or 3MF. JavaCSG builds its friendlier modelling API on top of it.

This repository belongs to the CSG family in abstractica-org, coordinated by the private project `csgworkshop` (its `PLAN.md` and `survey/2026-12-10/base.md`).

## Status


**Being onboarded** — paused since February 2025 at v0.6.0, without tests. Rendering through OpenSCAD fails on Linux and macOS today (a broken temp-file path here, and CmdLine dropping arguments). (2026-12-10)

## Quick start


```xml
<repositories>
    <repository><id>jitpack.io</id><url>https://jitpack.io</url></repository>
</repositories>
<dependency>
    <groupId>com.github.abstractica-org</groupId>
    <artifactId>JavaOpenSCAD</artifactId>
    <version>v0.6.0</version>
</dependency>
```

## Documentation

- [Knowledge tree](knowledge/)
- [Open decisions](decisions/)
- [For AI sessions](CLAUDE.md)
- [Fonts from a file](docs/fonts.md) — use an exact font without installing it
- [Licence](LICENSE) — Apache 2.0; third-party notices in [NOTICE](NOTICE)
