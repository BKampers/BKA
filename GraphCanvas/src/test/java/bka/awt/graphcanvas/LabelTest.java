/*
** © Bart Kampers
*/

package bka.awt.graphcanvas;

import bka.awt.graphcanvas.paintables.*;
import java.awt.*;
import java.awt.image.*;
import org.junit.*;
import static org.junit.Assert.assertTrue;


public class LabelTest {

    @Test
    public void testHaloKeepsTextReadableOnAnyBackground() {
        BufferedImage image = render(Color.RED);
        assertTrue(count(image, Color.BLACK) > 0);
        assertTrue(count(image, Color.WHITE) > 0);
    }

    private static BufferedImage render(Color background) {
        BufferedImage image = new BufferedImage(160, 80, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        graphics.setPaint(background);
        graphics.fillRect(0, 0, image.getWidth(), image.getHeight());
        VertexComponent vertex = new VertexComponent(new RoundVertexPaintable(new Dimension(20, 20)), new Point(80, 40));
        new Label(vertex, vertex.distancePositioner(new Point(80, 40)), "Label").paint(graphics);
        graphics.dispose();
        return image;
    }

    private static int count(BufferedImage image, Color color) {
        int matches = 0;
        int rgb = color.getRGB();
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                if (image.getRGB(x, y) == rgb) {
                    matches++;
                }
            }
        }
        return matches;
    }

}
