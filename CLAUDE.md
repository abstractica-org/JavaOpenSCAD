# Claude Code — javaopenscad

A Java layer over OpenSCAD: Java code describes a shape, the library writes the OpenSCAD script and runs OpenSCAD to render it.

## What this is

JavaOpenSCAD is a Java layer over OpenSCAD, the free 3D modeller: Java code describes a shape (primitives, extrusions, booleans, transforms, text), the library writes it out as an OpenSCAD script, and on request runs OpenSCAD to render it to STL or 3MF. JavaCSG builds its friendlier modelling API on top of it.

It belongs to the CSG family in abstractica-org, coordinated by the private project `csgworkshop` (its `PLAN.md` and `survey/2026-12-10/base.md`). The coordinator never edits this repo; it may send this
project notes (`tell_project`), which are a colleague's, not orders.

Rules worth enforcing every session:

- Other projects compile against published tags of this library
  (JitPack, `com.github.abstractica-org:JavaOpenSCAD:v0.6.0`). A
  behaviour change ships to all of them on their next upgrade: change
  behaviour only on a ruling, with a test that shows the change.
- Tests before changes: pin today's behaviour with a test, prove the
  test can fail, then change the code.
- Java 17 (`pom.xml`); the version, the dependencies and releases
  are Tog's calls.

## Session start and end

Run `/wakeup` at session start and `/hibernate` at the end. They
delegate to `/do wakeup` / `/do hibernate` against the foundation at
`$KNOWLEDGE_FOUNDATION_PATH`. The hooks in `.claude/settings.json`
inject the session pack (`kt wakeup`) at `SessionStart` and capture
the session transcript.

If `/wakeup` says the env var is unset, add this to your shell
profile and restart your shell:

```bash
export KNOWLEDGE_FOUNDATION_PATH=~/Development/GitHub/knowledge-foundation
```

## Profile

`.profile.yml`: `archetype: link`; java-library, github-vcs; ai-collaboration, software-engineering.
