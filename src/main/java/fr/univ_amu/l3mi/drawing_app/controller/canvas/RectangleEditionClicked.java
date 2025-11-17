package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.controller.DrawVisitor;
import fr.univ_amu.l3mi.drawing_app.model.Rectangle;
import fr.univ_amu.l3mi.drawing_app.model.Shape;
import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

public class RectangleEditionClicked implements ContextState {
	private Point2D pointClicked;
	
	private void strokeRectangleBetweenClickedPointAndMousePoint(CanvasControllerContext context, CanvasView view) {
		new DrawVisitor(view).visit(new Rectangle(pointClicked, context.getMousePoint(), Color.TRANSPARENT,
			context.getStrokeColor(), context.getStrokeWidth()));
	}
	
	public RectangleEditionClicked(Point2D pointClicked) {
		this.pointClicked = pointClicked;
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
	public void paint(CanvasControllerContext context, CanvasView view) {
		strokeRectangleBetweenClickedPointAndMousePoint(context, view);
	}
	
	@Override
	public void actionOnLeftMousePressed(CanvasControllerContext context, double x, double y) {
	    // nothing
	}
	
	@Override
	public void actionOnLeftMouseReleased(CanvasControllerContext context, double x, double y) {
		context.setMousePoint(new Point2D(x, y));
		Shape rectangle = new Rectangle(pointClicked, context.getMousePoint(), context.getFillColor(),
			context.getStrokeColor(), context.getShapeCanvasController().getStrokeWidth());
		context.applyCommand(new AddShapeCommand(rectangle));
		context.switchToRectangleEdition();
		context.repaint();
	}
	
	@Override
	public void actionOnMouseMoved(CanvasControllerContext context, double x, double y) {
		context.setMousePoint(new Point2D(x, y));
		context.getShapeCanvasController().repaint();
	}
}
