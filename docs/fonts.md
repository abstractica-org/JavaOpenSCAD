# Fonts from a file


OpenSCAD looks fonts up among those installed, and falls back to another font when one is missing. To use an exact font on every machine, register its file; generated scripts then start with `use <font file>`, which OpenSCAD reads as a font registration:

```java
JavaOpenSCAD os = new JavaOpenSCADImpl(false);
os.registerFontFile("fonts/JetBrainsMono-Bold.ttf");   // made absolute, forward slashes
OpenSCADTextFont font = os.textFont("JetBrains Mono", "Bold", "en", "latin");
```

The test font in `src/test/resources/fonts/` is JetBrains Mono Bold, SIL Open Font License 1.1 (`OFL.txt` beside it).

