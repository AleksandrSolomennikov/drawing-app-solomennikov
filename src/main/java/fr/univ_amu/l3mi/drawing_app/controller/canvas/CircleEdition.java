package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;

public class CircleEdition implements ContextState{
	private static final int CROSS_STROKE_WIDTH = 2;
	
	public void paint(CanvasControllerContext context, CanvasView view) {
		context.strokeCross(view, CROSS_STROKE_WIDTH);
	}
	
	public void actionOnLeftMousePressed(CanvasControllerContext context, double x, double y) {
		switchToCircleEditionClicked(context, x, y);
	}
	
	public void actionOnLeftMouseReleased(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	public void actionOnRightMousePressed(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	public void actionOnRightMouseReleased(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	public void actionOnMouseMoved(CanvasControllerContext context, double x, double y) {
		context.setMousePoint(new Point2D(x, y));
		context.getShapeCanvasController().repaint();
	}
	
	private void switchToCircleEditionClicked(CanvasControllerContext context, double x, double y) {
		context.setMousePoint(new Point2D(x, y));
		context.changeState(new CircleEditionClicked(new Point2D(x, y)));
	}
}
