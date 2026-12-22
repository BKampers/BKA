/*
** © Bart Kampers
** This code may not be used for any purpose that harms humans (including
** exploitation and discrimination), humanity, the environment or the
** universe.
*/
package bka.awt.graphcanvas.handlers;

import bka.awt.graphcanvas.*;
import bka.awt.graphcanvas.Label;
import bka.awt.graphcanvas.history.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;


public final class DragLabelHandler extends CanvasEventHandler {

    public DragLabelHandler(GraphCanvas canvas, Label label) {
        super(canvas);
        this.label = Objects.requireNonNull(label);
        this.originalElement = label.getElement();
        nearestElement = originalElement;
        originalPositioner = label.getPositioner();
    }

    @Override
    public CanvasUpdate mouseDragged(MouseEvent event) {
        Point cursor = event.getPoint();
        GraphComponent nearest = getCanvas().findNearestElement(cursor).orElseThrow();
        if (!nearest.equals(nearestElement)) {
            nearestElement = nearest;
        }
        nearestIndex = (nearestElement instanceof EdgeComponent edge) ? edge.nearestLineIndex(cursor) : -1;
        label.setPositioner(nearestElement.distancePositioner(cursor));
        return CanvasUpdate.REPAINT;
    }

    @Override
    public CanvasUpdate mouseReleased(MouseEvent event) {
        getCanvas().resetEventHandler();
        if (!Objects.equals(originalPositioner.computePosition(), label.getPositioner().computePosition())) {
            if (label.getElement().equals(nearestElement)) {
                getCanvas().addHistory(new PositionerMutation());
            }
            else {
                label.moveTo(nearestElement, nearestElement.distancePositioner(event.getPoint()));
                getCanvas().addHistory(new LabelReallocationMutation());
            }
        }
        return CanvasUpdate.REPAINT;
    }

    private Label getLabel() {
        return label;
    }

    private DistancePositioner getOriginalPositioner() {
        return originalPositioner;
    }

    @Override
    public void paint(Graphics2D graphics) {
        if (nearestElement != null) {
            if (nearestIndex >= 0) {
                ((EdgeComponent) nearestElement).paintHighlight(graphics, GraphCanvas.getLabelHighlightColor(), GraphCanvas.getHighlightStroke(), nearestIndex);
            }
            else {
                nearestElement.paintHighlight(graphics, GraphCanvas.getLabelHighlightColor(), GraphCanvas.getHighlightStroke());
            }
        }
        paintAnchorLine(graphics);
    }

    private void paintAnchorLine(Graphics2D graphics) {
        DistancePositioner positioner = label.getPositioner();
        Point labelPoint = positioner.computePosition();
        Point anchor = positioner.getAnchor();
        Paint paint = graphics.getPaint();
        Stroke stroke = graphics.getStroke();
        graphics.setPaint(ANCHOR_LINE_COLOR);
        graphics.setStroke(ANCHOR_LINE_STROKE);
        graphics.drawLine(labelPoint.x, labelPoint.y, anchor.x, anchor.y);
        graphics.setPaint(paint);
        graphics.setStroke(stroke);
    }


    private class PositionerMutation extends PropertyMutation<DistancePositioner> {

        public PositionerMutation() {
            super(Mutation.Type.RELOCATION, getLabel()::getPositioner, getLabel()::setPositioner, getOriginalPositioner());
        }

        @Override
        public String getBundleKey() {
            return "Label" + super.getBundleKey();
        }
    }


    private class LabelReallocationMutation extends Mutation.Symmetrical {

        public LabelReallocationMutation() {
            this.reallocatedLabel = label;
            historyElement = originalElement;
            historyPositioner = originalPositioner;
        }

        @Override
        public void revert() {
            GraphComponent oldElement = reallocatedLabel.getElement();
            DistancePositioner oldPositioner = reallocatedLabel.getPositioner();
            reallocatedLabel.moveTo(historyElement, historyElement.distancePositioner(historyPositioner.computePosition()));
            historyElement = oldElement;
            historyPositioner = oldPositioner;
        }

        @Override
        public Mutation.Type getType() {
            return Mutation.Type.RELOCATION;
        }

        @Override
        public String getBundleKey() {
            return "Label" + getType().getBundleKey();
        }

        private final Label reallocatedLabel;
        private GraphComponent historyElement;
        private DistancePositioner historyPositioner;
    }


    private static final Color ANCHOR_LINE_COLOR = Color.LIGHT_GRAY;
    private static final Stroke ANCHOR_LINE_STROKE = new BasicStroke(1f);

    private final Label label;
    private final DistancePositioner originalPositioner;
    private final GraphComponent originalElement;

    private GraphComponent nearestElement;
    private int nearestIndex = -1;

}
