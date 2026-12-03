/*
** © Bart Kampers
*/

package bka.awt.graphcanvas;

import bka.awt.graphcanvas.paintables.*;
import java.awt.*;
import java.util.function.*;
import org.junit.*;
import static org.junit.Assert.assertEquals;


public class EdgeDecorationPaintableTest {

    @Test
    public void testArrowheadAlreadyFitsTheIcon() {
        assertEquals(new Point(0, 0), arrowhead.translationToFit(ICON_EXTENT));
    }

    @Test
    public void testDiamondMovesFromTheLineStartIntoTheIcon() {
        assertEquals(new Point(6, 0), diamond.translationToFit(ICON_EXTENT));
    }

    private final EdgeDecorationPaintable arrowhead = new ArrowheadDecorationPaintable(LINE_START, LINE_END);
    private final EdgeDecorationPaintable diamond = new DiamondDecorationPaintable(LINE_START, LINE_END);

    private static final Supplier<Point> LINE_START = () -> new Point(-8, 0);
    private static final Supplier<Point> LINE_END = () -> new Point(8, 0);
    private static final int ICON_EXTENT = 7;

}
