package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

public class RectangleEdition implements ContextState {
	public static final int CROSS_STROKE_WIDTH = 2;
	
	private void strokeCross(CanvasControllerContext context, CanvasView view) {
		Point2D p1 = context.getMousePoint().add(new Point2D(10,0));
		Point2D p2 = context.getMousePoint().add(new Point2D(-10,0));
		view.drawLine(p1, p2, Color.BLACK, CROSS_STROKE_WIDTH);
		Point2D p3 = context.getMousePoint().add(new Point2D(0,10));
		Point2D p4 = context.getMousePoint().add(new Point2D(0,-10));
		view.drawLine(p3, p4, Color.BLACK, CROSS_STROKE_WIDTH);
	}
	
	private void switchToRectangleEditionClicked(CanvasControllerContext context, double x, double y){
		context.setMousePoint(new Point2D(x, y));
		context.changeState(new RectangleEditionClicked(new Point2D(x, y)));
	}
	
	
	public void paint(CanvasControllerContext context, CanvasView view) {
		strokeCross(context, view);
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
