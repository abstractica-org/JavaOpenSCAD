package org.abstractica.javaopenscad;

import org.abstractica.javaopenscad.impl.JavaOpenSCADImpl;
import org.abstractica.javaopenscad.intf.OpenSCADGeometry3D;
import org.abstractica.javaopenscad.intf.OpenSCADVector3D;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/** Needs OpenSCAD on the PATH; skipped where it is missing. */
class BoundingBoxTest
{
	static boolean openscadOnPath()
	{
		String path = System.getenv("PATH");
		if(path == null) return false;
		for(String dir : path.split(File.pathSeparator))
		{
			if(new File(dir, "openscad").canExecute() || new File(dir, "openscad.exe").canExecute()) return true;
		}
		return false;
	}

	@Test
	void boundingBoxOfAPyramid()
	{
		assumeTrue(openscadOnPath(), "openscad is not on the PATH");
		JavaOpenSCAD os = new JavaOpenSCADImpl(false);
		List<OpenSCADVector3D> v = new ArrayList<>();
		v.add(os.vector3D(-1, -2, 0));
		v.add(os.vector3D(3, -2, 0));
		v.add(os.vector3D(3, 4, 0));
		v.add(os.vector3D(-1, 4, 0));
		v.add(os.vector3D(1, 1, 5));
		// OpenSCAD's winding: clockwise seen from outside
		List<List<Integer>> f = List.of(
				List.of(0, 1, 2, 3),
				List.of(4, 1, 0),
				List.of(4, 2, 1),
				List.of(4, 3, 2),
				List.of(4, 0, 3));
		OpenSCADGeometry3D pyramid = os.polyhedron3D(v, f);
		OpenSCADVector3D min = os.getMin3D(pyramid);
		OpenSCADVector3D max = os.getMax3D(pyramid);
		assertEquals(-1, min.x(), 1e-6);
		assertEquals(-2, min.y(), 1e-6);
		assertEquals(0, min.z(), 1e-6);
		assertEquals(3, max.x(), 1e-6);
		assertEquals(4, max.y(), 1e-6);
		assertEquals(5, max.z(), 1e-6);
	}
}
