package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.model.Shape;
import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;

import java.util.ArrayList;
import java.util.List;

public class MoveMode implements ContextState{
	private static final int CROSS_STROKE_WIDTH = 2;
	
	public void paint(CanvasControllerContext context, CanvasView view) {
		context.strokeCross(view, CROSS_STROKE_WIDTH);
	}
	
	public void actionOnLeftMousePressed(CanvasControllerContext context, double x, double y) {
		List<Shape> shapesOnPointClicked = context.shapesContaining(new Point2D(x, y));
		if (!shapesOnPointClicked.isEmpty()) {
			//context.applyCommand(new DeleteShapesCommand(shapeToRemove));
			context.remove(shapesOnPointClicked.getLast());
			switchToMoveModeClicked(context, shapesOnPointClicked, x, y);
		}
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
	
	private void switchToMoveModeClicked(CanvasControllerContext context, List<Shape> shapesToMove, double x, double y) {
		//context.setMousePoint(new Point2D(x, y)); ?
		context.changeState(new MoveModeClicked(shapesToMove, context.getMousePoint()));
		context.setMousePoint(new Point2D(x, y));
	}
	
}
