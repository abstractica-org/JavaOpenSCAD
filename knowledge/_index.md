---
type: project-node
summary: "A Java layer over OpenSCAD: Java code describes a shape, the library writes the OpenSCAD script and runs OpenSCAD to render it."
---

# javaopenscad

A Java layer over OpenSCAD: Java code describes a shape, the library writes the OpenSCAD script and runs OpenSCAD to render it.

It belongs to the CSG family in abstractica-org, coordinated by the private project `csgworkshop` (its `PLAN.md` and `survey/2026-12-10/base.md`).

## Where things are

- `src/main/java/org/abstractica/javaopenscad/JavaOpenSCAD.java` — the
  interface; `impl/JavaOpenSCADImpl.java` and `impl/operationsimpl/`
  (one class per OpenSCAD operation) implement it.
- `intf/` — the geometry and vector types; `intf/text/` — text.
- `stl/` — a small STL reader/writer.
- `tests/` — demo `main`s, in `src/main` (not unit tests).

## Shape

Each operation is a node that writes its own OpenSCAD code with CodeBuilder; identical subtrees become numbered modules (`M18`…). Rendering writes a temp script and runs OpenSCAD through CmdLine.

## Known problems (survey, 2026-12-10)

- **Broken temp path on Linux and macOS**: it builds `/tmptmpMinMax.stl` (missing slash).
- Rendering depends on CmdLine, which drops arguments on Linux and macOS.
- The script text is deterministic, but module numbers depend on what was built earlier in the same JVM, and loaded files appear as absolute paths.
- No tests; demo programs in `src/main`; no licence file.

This tree holds what is learned about the library as work on it
proceeds; the survey is the starting point.
