package org.abstractica.javaopenscad;

import org.abstractica.javaopenscad.impl.JavaOpenSCADImpl;
import org.abstractica.javaopenscad.intf.OpenSCADGeometry2D;
import org.abstractica.javaopenscad.intf.OpenSCADVector2D;
import org.abstractica.javaopenscad.intf.text.OpenSCADTextAlignment;
import org.abstractica.javaopenscad.intf.text.OpenSCADTextAttributes;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.awt.Font;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.Rectangle2D;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * A registered font file is used by OpenSCAD without the font being installed.
 * The font is JetBrains Mono Bold (SIL OFL 1.1, test/resources/fonts/OFL.txt).
 */
class FontFileTest
{
	private static final String TEXT = "Hello 123";
	private static final double SIZE = 10;

	@TempDir
	Path tmp;

	private Path fontFile() throws Exception
	{
		Path p = tmp.resolve("JetBrainsMono-Bold.ttf");
		try(InputStream in = getClass().getResourceAsStream("/fonts/JetBrainsMono-Bold.ttf"))
		{
			Files.copy(in, p);
		}
		return p;
	}

	private static OpenSCADGeometry2D text(JavaOpenSCAD os)
	{
		OpenSCADTextAttributes attr = os.textAttributes(
				os.textFont("JetBrains Mono", "Bold", "en", "latin"),
				os.textSize(SIZE, 1.0),
				os.textAlignment(OpenSCADTextAlignment.Direction.LEFT_TO_RIGHT,
						OpenSCADTextAlignment.Horizontal.LEFT,
						OpenSCADTextAlignment.Vertical.BASELINE));
		return os.text(TEXT, attr, 32);
	}

	@Test
	void generatedScriptStartsWithUseOfTheFontFile() throws Exception
	{
		JavaOpenSCAD os = new JavaOpenSCADImpl(false);
		Path font = fontFile();
		os.registerFontFile(font.toString());
		os.registerFontFile(font.toString()); // twice: no effect
		String abs = font.toAbsolutePath().normalize().toString().replace('\\', '/');
		assertEquals(List.of(abs), os.registeredFontFiles());
		Path scad = tmp.resolve("t.scad");
		os.generateOpenSCADFile(scad.toString(), text(os));
		List<String> lines = Files.readAllLines(scad);
		assertEquals("use <" + abs + ">", lines.get(0));
		assertTrue(lines.stream().anyMatch(l -> l.contains("font = \"JetBrains Mono:style=Bold\"")));
	}

	@Test
	void missingFontFileIsRejected()
	{
		JavaOpenSCAD os = new JavaOpenSCADImpl(false);
		assertThrows(IllegalArgumentException.class,
				() -> os.registerFontFile(tmp.resolve("nope.ttf").toString()));
	}

	@Test
	void openSCADRendersTextWithTheRegisteredFont() throws Exception
	{
		assumeTrue(BoundingBoxTest.openscadOnPath(), "openscad is not on the PATH");
		// Without registering: OpenSCAD falls back to some other installed font
		JavaOpenSCAD fallback = new JavaOpenSCADImpl(false);
		OpenSCADGeometry2D t0 = text(fallback);
		double fallbackWidth = fallback.getMax2D(t0).x() - fallback.getMin2D(t0).x();

		JavaOpenSCAD os = new JavaOpenSCADImpl(false);
		Path font = fontFile();
		os.registerFontFile(font.toString());
		OpenSCADGeometry2D t = text(os);
		OpenSCADVector2D min = os.getMin2D(t);
		OpenSCADVector2D max = os.getMax2D(t);

		// Reference: the same glyphs' outline bounds from the font file through Java2D.
		// OpenSCAD's size is 0.72 of an em (FreeType at 72 dpi vs. OpenSCAD's 100 units).
		Font awt = Font.createFont(Font.TRUETYPE_FONT, font.toFile()).deriveFont((float) (SIZE / 0.72));
		GlyphVector gv = awt.createGlyphVector(new FontRenderContext(null, true, true), TEXT);
		Rectangle2D ref = gv.getOutline().getBounds2D(); // y grows downward in Java2D
		System.out.printf("fallback width %.4f; registered [%.4f,%.4f]-[%.4f,%.4f]; reference [%.4f,%.4f]-[%.4f,%.4f]%n",
				fallbackWidth, min.x(), min.y(), max.x(), max.y(),
				ref.getMinX(), -ref.getMaxY(), ref.getMaxX(), -ref.getMinY());

		double width = max.x() - min.x();
		assertTrue(Math.abs(width - fallbackWidth) > 0.5,
				"registered font should differ from the fallback: " + width + " vs " + fallbackWidth);
		// OpenSCAD's FreeType outlines come out about 0.1% larger than Java2D's (73.999 vs 73.928
		// wide here); the fallback font misses by more than 10.
		double tol = 0.1;
		assertEquals(ref.getMinX(), min.x(), tol);
		assertEquals(ref.getMaxX(), max.x(), tol);
		assertEquals(-ref.getMaxY(), min.y(), tol);
		assertEquals(-ref.getMinY(), max.y(), tol);
	}
}
