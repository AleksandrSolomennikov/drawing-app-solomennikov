package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.model.Polygon;
import fr.univ_amu.l3mi.drawing_app.model.Shape;
import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;

import java.util.ArrayList;
import java.util.List;

public class PolygonEditionClicked implements ContextState{
	private final Point2D pointClicked;
	private static final int CROSS_STROKE_WIDTH = 2;
	private final List<Point2D> points = new ArrayList<>();
	
	public PolygonEditionClicked(Point2D pointClicked) {
		this.pointClicked = pointClicked;
	}
	
	public PolygonEditionClicked(List<Point2D> points) {
		this.points.addAll(points);
		pointClicked = points.getLast();
	}
	
	public void paint(CanvasControllerContext context, CanvasView view) {
		context.strokeCross(view, CROSS_STROKE_WIDTH);
		strokeLine(context, view);
	}
	
	public void actionOnLeftMousePressed(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	public void actionOnLeftMouseReleased(CanvasControllerContext context, double x, double y) {
		List<Point2D> edgePoints = new ArrayList<>();
		
		edgePoints.add(points.getLast());
		points.add(new Point2D(x, y));
		edgePoints.add(points.getLast());
		
		Shape line = new Polygon(edgePoints, context.getFillColor(), context.getStrokeColor(), context.getStrokeWidth());
		context.addShape(line);
		context.repaint();
		
		PolygonEdition.incrementEdges();
		
		
		switchToPolygonEdition(context, x, y, points);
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
	
	private void strokeLine(CanvasControllerContext context, CanvasView view) {
		Point2D startPoint = points.getLast();
		Point2D endPoint = context.getMousePoint();
		
		view.drawLine(startPoint, endPoint, context.getStrokeColor(), context.getStrokeWidth());
		
	}
	
	private void switchToPolygonEdition(CanvasControllerContext context, double x, double y, List<Point2D> points) {
		context.setMousePoint(new Point2D(x, y));
		context.changeState(new PolygonEdition(points));
	}
	
	
}
