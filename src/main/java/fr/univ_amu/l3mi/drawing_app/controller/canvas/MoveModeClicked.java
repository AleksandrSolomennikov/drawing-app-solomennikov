package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.controller.DrawVisitor;
import fr.univ_amu.l3mi.drawing_app.model.*;
import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

import java.util.List;

public class MoveModeClicked implements ContextState{
	private final List<Shape> shapesToMove;
	private final Point2D firstClickPoint;
	private Point2D lastMousePosition;
	
	public MoveModeClicked(List<Shape> shapesToMove, Point2D lastMousePosition) {
		this.shapesToMove = shapesToMove;
		this.lastMousePosition = lastMousePosition;
		this.firstClickPoint = lastMousePosition;
	}
	
	public void paint(CanvasControllerContext context, CanvasView view) {
		strokeShapesInMovement(context, view);
	}
	
	public void actionOnLeftMousePressed(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	public void actionOnLeftMouseReleased(CanvasControllerContext context, double x, double y) {
		context.setMousePoint(new Point2D(x, y));

		
		/*for (Shape shape : shapesToMove) {
			shape.translate(100, 100);
			context.addShape(shape);
		}*/
		
		//Shape movedShape = shapesToMove.getLast();
		
		//context.addShape(movedShape);
		Point2D translatingVector = translatingVector(firstClickPoint, new Point2D(x, y));
		shapesToMove.getLast().translate(-translatingVector.getX(), -translatingVector.getY());
		
		context.applyCommand(new MoveShapesCommand(shapesToMove, translatingVector.getX(), translatingVector.getY()));
		
		context.switchToMoveMode();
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
	
	
	private void strokeShapesInMovement(CanvasControllerContext context, CanvasView view) {
		Shape topShape = shapesToMove.getLast();
		Point2D mousePosition = context.getMousePoint();
		Point2D translatingVector = translatingVector(lastMousePosition, mousePosition);
		topShape.translate(translatingVector.getX(), translatingVector.getY());
		
		lastMousePosition = lastMousePosition.add(translatingVector);
		
		shapesToMove.set(shapesToMove.size() - 1, topShape);
		
		DrawVisitor visitor = new DrawVisitor(view);
		visitor.drawShape(topShape);
	}
	
	
	private Point2D translatingVector(Point2D from, Point2D to) {
		return new Point2D(to.getX() - from.getX(), to.getY() - from.getY());
	}
}
