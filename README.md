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

## Fonts from a file

OpenSCAD looks fonts up among those installed, and falls back to another font when one is missing. To use an exact font on every machine, register its file; generated scripts then start with `use <font file>`, which OpenSCAD reads as a font registration:

```java
JavaOpenSCAD os = new JavaOpenSCADImpl(false);
os.registerFontFile("fonts/JetBrainsMono-Bold.ttf");   // made absolute, forward slashes
OpenSCADTextFont font = os.textFont("JetBrains Mono", "Bold", "en", "latin");
```

The test font in `src/test/resources/fonts/` is JetBrains Mono Bold, SIL Open Font License 1.1 (`OFL.txt` beside it).

## Documentation

- [Knowledge tree](knowledge/)
- [Open decisions](decisions/)
- [For AI sessions](CLAUDE.md)

## Licence

Apache License 2.0 — see LICENSE. Copyright 2022-2026 Tog Grundtvig.

- Contains the font JetBrains Mono Bold (SIL OFL 1.1) as a test resource; licence text in `src/test/resources/fonts/OFL.txt`.
