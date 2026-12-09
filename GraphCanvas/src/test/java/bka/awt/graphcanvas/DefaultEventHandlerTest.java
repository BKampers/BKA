/*
** © Bart Kampers
*/

package bka.awt.graphcanvas;

import bka.awt.graphcanvas.paintables.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.function.*;
import javax.swing.*;
import static org.junit.Assert.*;
import org.junit.*;


public class DefaultEventHandlerTest {

    @Before
    public void init() {
        canvas = new GraphCanvas(CONTEXT);
        vertex = new VertexComponent(new SquareVertexPaintable(new Dimension(100, 100)), new Point(0, 0));
        canvas.addVertex(vertex);
    }

    @Test
    public void testLeavingTheBorderDropsTheResizeCursor() {
        assertEquals(Cursor.E_RESIZE_CURSOR, canvas.handleMouseMoved(moved(50, 0)).getCursorType());
        assertEquals(Cursor.DEFAULT_CURSOR, canvas.handleMouseMoved(moved(54, 0)).getCursorType());
    }

    @Test
    public void testPressJustOutsideTheBorderStillResizes() {
        canvas.handleMouseMoved(moved(50, 0));
        canvas.handleMousePressed(pressed(54, 0));
        canvas.handleMouseDragged(dragged(80, 0));
        assertEquals(new Point(0, 0), vertex.getLocation());
        assertEquals(160, vertex.getDimension().width);
    }

    @Test
    public void testPressOutsideTheBorderMovesTheVertex() {
        canvas.handleMouseMoved(moved(54, 0));
        canvas.handleMousePressed(pressed(54, 0));
        canvas.handleMouseDragged(dragged(64, 0));
        assertEquals(new Point(10, 0), vertex.getLocation());
        assertEquals(100, vertex.getDimension().width);
    }

    private static MouseEvent moved(int x, int y) {
        return event(MouseEvent.MOUSE_MOVED, x, y, 0, MouseEvent.NOBUTTON);
    }

    private static MouseEvent pressed(int x, int y) {
        return event(MouseEvent.MOUSE_PRESSED, x, y, 1, MouseEvent.BUTTON1);
    }

    private static MouseEvent dragged(int x, int y) {
        return event(MouseEvent.MOUSE_DRAGGED, x, y, 0, MouseEvent.BUTTON1);
    }

    private static MouseEvent event(int id, int x, int y, int clickCount, int button) {
        return new MouseEvent(SOURCE, id, 0, 0, x, y, clickCount, false, button);
    }

    private GraphCanvas canvas;
    private VertexComponent vertex;

    private static final Component SOURCE = new JPanel();
    private static final ApplicationContext CONTEXT = new ApplicationContext() {

        @Override
        public void showVertexMenu(VertexComponent vertex, Point location) {
        }

        @Override
        public void showEdgeMenu(EdgeComponent edge, Point location) {
        }

        @Override
        public void editString(String input, Point location, Consumer<String> onApply) {
        }

        @Override
        public void requestUpdate(CanvasUpdate update) {
        }

        @Override
        public boolean createEdgeAllowed() {
            return false;
        }

        @Override
        public Optional<VertexComponent> createVertexComponent(Point location) {
            return Optional.empty();
        }

        @Override
        public Optional<EdgeComponent> createEdgeComponent(VertexComponent origin, VertexComponent terminus) {
            return Optional.empty();
        }
    };

}
