/*
** © Bart Kampers
** This code may not be used for any purpose that harms humans (including
** exploitation and discrimination), humanity, the environment or the
** universe.
*/
package bka.awt.graphcanvas.paintables;

import bka.awt.graphcanvas.Paintable;
import java.awt.*;
import java.util.*;


public abstract class AttributedPaintable implements Paintable {

    @Override
    public final void setPaint(Object key, Paint paint) {
        paints.put(key, paint);
    }

    @Override
    public final Paint getPaint(Object key) {
        return paints.get(key);
    }

    @Override
    public final void setStroke(Object key, Stroke stroke) {
        strokes.put(key, stroke);
    }

    @Override
    public final Stroke getStroke(Object key) {
        return strokes.get(key);
    }

    @Override
    public final Collection<Object> getPaintKeys() {
        return paints.keySet();
    }

    @Override
    public final Collection<Object> getStrokeKeys() {
        return strokes.keySet();
    }

    private final Map<Object, Paint> paints = new HashMap<>();
    private final Map<Object, Stroke> strokes = new HashMap<>();

}
