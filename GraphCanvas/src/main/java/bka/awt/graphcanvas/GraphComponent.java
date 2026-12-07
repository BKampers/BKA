/*
** © Bart Kampers
** This code may not be used for any purpose that harms humans (including
** exploitation and discrimination), humanity, the environment or the
** universe.
*/
package bka.awt.graphcanvas;

import bka.awt.*;
import java.awt.*;
import java.util.*;
import java.util.function.*;

public abstract sealed class GraphComponent implements Renderer permits EdgeComponent, VertexComponent {

    public abstract void paintHighlight(Graphics2D graphics, Color color, Stroke stroke);

    public abstract void move(Point vector);

    public abstract Paintable getPaintable();

    public abstract long squareDistance(Point point);

    public abstract Supplier<Point> distancePositioner(Point point);

    public Collection<Paintable> getCustomizablePaintables() {
        return Collections.emptyList();
    }

    public final void addLabel(Label label) {
        if (!labels.add(label)) {
            throw new IllegalArgumentException("Element already owns label " + label.getText());
        }
    }

    public final void removeLabel(Label label) {
        if (!labels.remove(label)) {
            throw new IllegalArgumentException("Element does not own label " + label.getText());
        }
    }

    public final Collection<Label> getLabels() {
        return Collections.unmodifiableCollection(labels);
    }

    public final void paintLabels(Graphics2D graphics) {
        labels.forEach(label -> label.paint(graphics));
    }

    private final Collection<Label> labels = new HashSet<>();

}
