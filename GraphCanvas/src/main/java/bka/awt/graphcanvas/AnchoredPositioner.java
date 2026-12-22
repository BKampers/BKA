/*
** © Bart Kampers
** This code may not be used for any purpose that harms humans (including
** exploitation and discrimination), humanity, the environment or the
** universe.
*/
package bka.awt.graphcanvas;

import java.awt.*;
import java.util.*;
import java.util.function.*;


public final class AnchoredPositioner implements DistancePositioner {

    public AnchoredPositioner(Supplier<Point> position, Supplier<Point> anchor) {
        this.position = Objects.requireNonNull(position);
        this.anchor = Objects.requireNonNull(anchor);
    }

    @Override
    public Point computePosition() {
        return position.get();
    }

    @Override
    public Point getAnchor() {
        return anchor.get();
    }

    private final Supplier<Point> position;
    private final Supplier<Point> anchor;

}
