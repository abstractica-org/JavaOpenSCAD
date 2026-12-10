# Delegation — javaopenscad

JavaOpenSCAD is a plain Java library in the JavaCSG family; other
projects compile against its published JitPack tags. Its worth is
the OpenSCAD scripts it writes — every JavaCSG part printed so far came through them, so a change in the generated text can change a printed part. What is expensive to undo here is a silent behaviour
change that ships in a tag, or a public API shape that others build on.

## A driven run may decide on its own

- Housekeeping: the knowledge tree, `README.md` Status, `STARTUP.md`,
  crystallizing session logs, decision-record shape, `kt check` fixes.
- Add JUnit 5 as a test-scoped dependency (with the Surefire plugin),
  and nothing else in the build.
- Add tests that pin today's behaviour, each proven able to fail by a
  one-line change, without changing `src/main`.
- Fix the known bugs listed here, each with a test that fails before
  the fix and passes after it:
  - the temp-file path built without a separator (`/tmptmpMinMax.stl`)
- Move demo programs out of `src/main` into tests or `examples/`,
  without changing what they show.
- Carry out a ruling already made, exactly as ruled.
- Write decision records proposing the next cleanup or design step.
- Work on a branch, open a pull request, and merge it into `main` once
  a fresh-context review approves it.

## Always goes to Tog

- Any other change to what the library does, and any change to its
  public API (interfaces, factory methods, names).
- Deleting or weakening a test, or marking one as skipped.
- Releases: version numbers and tags.
- The dependency list beyond JUnit, the Java version, the build.
- The licence.
- Anything in another repository.

_Approved by Tog, 2026-12-10, as drafted in decisions/2026-12-10-approve-the-autopilot-delegation-for-javaopenscad.md._
