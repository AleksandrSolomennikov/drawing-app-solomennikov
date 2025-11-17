package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.controller.DrawVisitor;
import fr.univ_amu.l3mi.drawing_app.model.Circle;
import fr.univ_amu.l3mi.drawing_app.model.Shape;
import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;

public class CircleEditionClicked implements ContextState{
	Point2D pointClicked;
	
	public CircleEditionClicked(Point2D pointClicked) {
		this.pointClicked = pointClicked;
	}
	
	public void paint(CanvasControllerContext context, CanvasView view) {
		strokeCircleBetweenClickedPointAndMousePoint(context, view);
	}
	
	public void actionOnLeftMousePressed(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	public void actionOnLeftMouseReleased(CanvasControllerContext context, double x, double y) {
		context.setMousePoint(new Point2D(x, y));
		Shape circle = new Circle(pointClicked, context.getMousePoint(), context.getFillColor(),
			context.getStrokeColor(), context.getShapeCanvasController().getStrokeWidth());
		context.applyCommand(new AddShapeCommand(circle));
		context.switchToCircleEdition();
		context.repaint();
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
	
	private void strokeCircleBetweenClickedPointAndMousePoint(CanvasControllerContext context, CanvasView view) {
		new DrawVisitor(view).visit(new Circle(pointClicked, context.getMousePoint(), context.getFillColor(),
			context.getStrokeColor(), context.getShapeCanvasController().getStrokeWidth()));
	}
}
