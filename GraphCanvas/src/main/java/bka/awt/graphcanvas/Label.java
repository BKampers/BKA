/*
** © Bart Kampers
** This code may not be used for any purpose that harms humans (including
** exploitation and discrimination), humanity, the environment or the
** universe.
*/
package bka.awt.graphcanvas;

import java.awt.*;
import java.awt.font.*;
import java.util.*;
import java.util.function.*;


public final class Label {

    public Label(GraphComponent element, Supplier<Point> positioner, String text) {
        this.element = Objects.requireNonNull(element);
        setPositioner(positioner);
        setText(text);
    }

    public void moveTo(GraphComponent element, Supplier<Point> positioner) {
        this.element.removeLabel(this);
        this.element = Objects.requireNonNull(element);
        this.element.addLabel(this);
        setPositioner(positioner);
    }

    public GraphComponent getElement() {
        return element;
    }

    public final void setText(String text) {
        this.text = Objects.requireNonNull(text);
    }

    public String getText() {
        return text;
    }

    public final void setPositioner(Supplier<Point> positioner) {
        this.positioner = Objects.requireNonNull(positioner);
    }

    public Supplier<Point> getPositioner() {
        return positioner;
    }

    public Optional<Rectangle> getBounds() {
        return (bounds == null)
            ? Optional.empty()
            : Optional.of(new Rectangle(bounds));
    }

    public void paint(Graphics2D graphics) {
        FontMetrics metrics = graphics.getFontMetrics();
        bounds = computeBounds(metrics);
        Shape textShape = textShape(graphics, metrics);
        Paint paint = graphics.getPaint();
        Stroke stroke = graphics.getStroke();
        graphics.setStroke(HALO_STROKE);
        graphics.setPaint(HALO_COLOR);
        graphics.draw(textShape);
        graphics.setPaint(TEXT_COLOR);
        graphics.fill(textShape);
        graphics.setPaint(paint);
        graphics.setStroke(stroke);
    }

    private Shape textShape(Graphics2D graphics, FontMetrics metrics) {
        GlyphVector glyphs = graphics.getFont().createGlyphVector(graphics.getFontRenderContext(), text);
        float baseline = bounds.y + bounds.height - metrics.getDescent();
        return glyphs.getOutline(bounds.x, baseline);
    }

    private Rectangle computeBounds(FontMetrics metrics) {
        Point position = positioner.get();
        int width = metrics.stringWidth(text);
        int height = metrics.getHeight();
        return new Rectangle(position.x - width / 2, position.y - height / 2, width, height);
    }

    private GraphComponent element;

    private Supplier<Point> positioner;
    private String text;

    private Rectangle bounds;

    private static final Color TEXT_COLOR = Color.BLACK;
    private static final Color HALO_COLOR = Color.WHITE;
    private static final Stroke HALO_STROKE = new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);

}
