package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.model.Shape;
import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public class DeleteMode implements ContextState{
	public void paint(CanvasControllerContext context, CanvasView view) {
		strokeEraser(view, context);
	}
	
	public void actionOnLeftMousePressed(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	public void actionOnLeftMouseReleased(CanvasControllerContext context, double x, double y) {
		List<Shape> containedShapesOnPointClicked = context.shapesContaining(new Point2D(x, y));
		if (!containedShapesOnPointClicked.isEmpty()) {
			context.applyCommand(new DeleteShapesCommand(containedShapesOnPointClicked));
			//context.remove(containedShapesOnPointClicked.getLast());
		}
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
	
	private void strokeEraser(CanvasView view, CanvasControllerContext context) {
		Point2D p1 = context.getMousePoint().add(new Point2D(-5,5));
		Point2D p2 = context.getMousePoint().add(new Point2D(5,-5));
		view.drawLine(p1, p2, Color.BLACK, 2);
		
		Point2D p3 = context.getMousePoint().add(new Point2D(5,5));
		Point2D p4 = context.getMousePoint().add(new Point2D(-5,-5));
		view.drawLine(p3, p4, Color.BLACK, 2);
	}
}
