package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

public class RectangleEdition implements ContextState {
	public static final int CROSS_STROKE_WIDTH = 2;
	
	private void switchToRectangleEditionClicked(CanvasControllerContext context, double x, double y){
		context.setMousePoint(new Point2D(x, y));
		context.changeState(new RectangleEditionClicked(new Point2D(x, y)));
	}
	
	
	public void paint(CanvasControllerContext context, CanvasView view) {
		context.strokeCross(view, CROSS_STROKE_WIDTH);
	}
	
	@Override
	public void actionOnRightMousePressed(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	@Override
	public void actionOnRightMouseReleased(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	@Override
	public void actionOnLeftMousePressed(CanvasControllerContext context, double x, double y) {
		switchToRectangleEditionClicked(context, x, y);
	}
	
	@Override
	public void actionOnLeftMouseReleased(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	@Override
	public void actionOnMouseMoved(CanvasControllerContext context, double x, double y) {
		context.setMousePoint(new Point2D(x, y));
		context.getShapeCanvasController().repaint();
	}
}
