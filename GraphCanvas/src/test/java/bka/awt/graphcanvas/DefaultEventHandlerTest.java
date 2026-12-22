/*
** © Bart Kampers
*/

package bka.awt.graphcanvas;

import bka.awt.graphcanvas.handlers.DragLabelHandler;
import bka.awt.graphcanvas.paintables.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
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
    public void testDraggingALabelDrawsALineToTheAnchor() {
        DistancePositioner positioner = (DistancePositioner) vertex.distancePositioner(new Point(0, -80));
        assertEquals(new Point(0, -80), positioner.computePosition());
        assertEquals(new Point(0, -50), positioner.getAnchor());
        BufferedImage image = new BufferedImage(200, 200, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        graphics.setPaint(Color.WHITE);
        graphics.fillRect(0, 0, image.getWidth(), image.getHeight());
        graphics.translate(100, 100);
        new DragLabelHandler(canvas, new Label(vertex, positioner, "A")).paint(graphics);
        graphics.dispose();
        assertEquals(Color.LIGHT_GRAY.getRGB(), image.getRGB(100, 35));
    }

    @Test
    public void testAnchorLineFollowsTheElementTheLabelMovesTo() {
        VertexComponent target = new VertexComponent(new SquareVertexPaintable(new Dimension(100, 100)), new Point(300, 0));
        canvas.addVertex(target);
        Label label = new Label(vertex, vertex.distancePositioner(new Point(0, -80)), "A");
        DragLabelHandler handler = new DragLabelHandler(canvas, label);
        handler.mouseDragged(dragged(300, -80));
        DistancePositioner positioner = (DistancePositioner) label.getPositioner();
        assertEquals(vertex, label.getElement());
        assertEquals(new Point(300, -80), positioner.computePosition());
        assertEquals(new Point(300, -50), positioner.getAnchor());
        BufferedImage image = new BufferedImage(400, 160, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        graphics.setPaint(Color.WHITE);
        graphics.fillRect(0, 0, image.getWidth(), image.getHeight());
        graphics.translate(0, 100);
        handler.paint(graphics);
        graphics.dispose();
        assertEquals(Color.LIGHT_GRAY.getRGB(), image.getRGB(300, 35));
        assertEquals(Color.WHITE.getRGB(), image.getRGB(0, 35));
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
