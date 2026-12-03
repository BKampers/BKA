/*
** © Bart Kampers
*/

package bka.awt.graphcanvas;

import bka.awt.graphcanvas.paintables.*;
import java.awt.*;
import org.junit.*;
import static org.junit.Assert.*;


public final class SquareVertexPaintableTest {

    @Test
    public void testResizeToCenterDoesNotThrow() {
        SquareVertexPaintable square = new SquareVertexPaintable(new Dimension(20, 20));
        Point location = new Point(50, 50);
        square.resize(location, location, ResizeDirection.NORTH_EAST);
        Point connector = square.getConnectorPoint(location, new Point(80, 60));
        assertNotNull(connector);
        assertEquals(2, square.getWidth());
        assertEquals(2, square.getHeight());
    }

}
