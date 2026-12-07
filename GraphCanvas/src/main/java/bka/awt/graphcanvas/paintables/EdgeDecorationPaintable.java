/*
** © Bart Kampers
** This code may not be used for any purpose that harms humans (including
** exploitation and discrimination), humanity, the environment or the
** universe.
*/
package bka.awt.graphcanvas.paintables;

import bka.awt.graphcanvas.CanvasUtil;
import java.awt.*;
import java.util.*;
import java.util.function.*;

public abstract class EdgeDecorationPaintable extends AttributedPaintable {
    
    public interface Factory {
        EdgeDecorationPaintable create(Supplier<Point> startPoint, Supplier<Point> endPoint);
    }
    
    protected abstract Polygon getPolygon();
    
    protected EdgeDecorationPaintable(Supplier<Point> startPoint, Supplier<Point> endPoint) {
        this.startPoint = Objects.requireNonNull(startPoint);
        this.endPoint = Objects.requireNonNull(endPoint);
    }

    protected final void paint(Graphics2D graphics, Runnable painter) {
        Point lineStart = getStartPoint().get();
        Point lineEnd = getEndPoint().get();
        double angle = rotation(lineStart, lineEnd);
        Point location = location(lineStart, lineEnd);
        graphics.translate(location.x, location.y);
        graphics.rotate(angle);
        painter.run();
        graphics.rotate(-angle);
        graphics.translate(-location.x, -location.y);
    }

    /**
     * @param start point
     * @param end point
     * @return angle to rotate a decoration, so that it tilts to the slope of the line from start point to end point.
     */
    protected final double rotation(Point start, Point end) {
        double angle = Math.atan(CanvasUtil.slope(start, end));
        if (end.x < start.x) {
            return angle + Math.PI;
        }
        return angle;
    }

    /**
     * @param start
     * @param end
     * @return location between start and end where this decoration is to be painted
     */
    protected Point location(Point start, Point end) {
        return coordinateOnLine(start, end, 0.5f);
    }

    /**
     * @param lineCount number of lines the edge consists of, at least 1
     * @return index of the line of the edge on which this decoration is to be painted
     */
    public int lineIndex(int lineCount) {
        return (lineCount - 1) / 2;
    }

    /**
     * @param extent half the size of a square centered on the origin
     * @return translation that keeps this decoration inside that square
     */
    public final Point translationToFit(int extent) {
        return translationToFit(extent, extent);
    }

    /**
     * @param horizontalExtent half the width of an area centered on the origin
     * @param verticalExtent half the height of that area
     * @return translation that keeps this decoration inside that area
     */
    public final Point translationToFit(int horizontalExtent, int verticalExtent) {
        Point anchor = location(startPoint.get(), endPoint.get());
        Rectangle bounds = getPolygon().getBounds();
        return new Point(
            axisTranslation(anchor.x + bounds.x, anchor.x + bounds.x + bounds.width, horizontalExtent),
            axisTranslation(anchor.y + bounds.y, anchor.y + bounds.y + bounds.height, verticalExtent));
    }

    private static int axisTranslation(int minimum, int maximum, int extent) {
        int towardMaximum = -extent - minimum;
        int towardMinimum = extent - maximum;
        if (towardMaximum <= 0 && 0 <= towardMinimum) {
            return 0;
        }
        if (0 < towardMaximum) {
            return towardMaximum;
        }
        return towardMinimum;
    }

    protected static Point coordinateOnLine(Point start, Point end, float position) {
        return new Point(
            Math.round(start.x + (end.x - start.x) * position),
            Math.round(start.y + (end.y - start.y) * position));
    }

    protected final void drawBorder(Graphics2D graphics, Paint paint, Stroke stroke) {
        graphics.setPaint(paint);
        graphics.setStroke(stroke);
        graphics.drawPolygon(getPolygon());
    }

    protected final void fill(Graphics2D graphics, Paint paint) {
        graphics.setPaint(paint);
        graphics.fillPolygon(getPolygon());
    }
    
    public final Supplier<Point> getStartPoint() {
        return startPoint;
    }

    public final Supplier<Point> getEndPoint() {
        return endPoint;
    }

    public final void setCentered(boolean centered) {
        this.centered = centered;
    }

    protected final boolean isCentered() {
        return centered;
    }

    private final Supplier<Point> startPoint;
    private final Supplier<Point> endPoint;

    private boolean centered;

    
}
