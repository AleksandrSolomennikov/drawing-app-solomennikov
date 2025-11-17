package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.model.Polygon;
import fr.univ_amu.l3mi.drawing_app.model.Shape;
import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;

import java.util.ArrayList;
import java.util.List;

public class PolygonEdition implements ContextState{
	private static final int CROSS_STROKE_WIDTH = 2;
	private static int nbEdges = 0;
	
	private final List<Point2D> points = new ArrayList<>();
	
	public PolygonEdition() {}
	
	public PolygonEdition(List<Point2D> points) {
		this.points.addAll(points);
	}
	
	public static void incrementEdges() {
		nbEdges++;
	}
	
	public void paint(CanvasControllerContext context, CanvasView view) {
		context.strokeCross(view, CROSS_STROKE_WIDTH);
	}
	
	public void actionOnLeftMousePressed(CanvasControllerContext context, double x, double y) {
		
		if (points.isEmpty()) {
			points.add(new Point2D(x, y));
		}
		
		switchToPolygonEditionClicked(context, x, y, points);
		
		
	}
	
	public void actionOnLeftMouseReleased(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	public void actionOnRightMousePressed(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	public void actionOnRightMouseReleased(CanvasControllerContext context, double x, double y) {
		Shape polygon = new Polygon(points, context.getFillColor(), context.getStrokeColor(), context.getStrokeWidth());
		points.clear();
		
		List<Shape> shapes = context.getShapeCanvasController().getShapeContainer().getShapes();
		
		// removing blank lines
		
		while (nbEdges != 0) {
			context.remove(shapes.getLast());
			nbEdges--;
		}
		
		context.applyCommand(new AddShapeCommand(polygon));
		context.repaint();
	}
	
	public void actionOnMouseMoved(CanvasControllerContext context, double x, double y) {
		context.setMousePoint(new Point2D(x, y));
		context.getShapeCanvasController().repaint();
	}
	
	private void switchToPolygonEditionClicked(CanvasControllerContext context, double x, double y, List<Point2D> points) {
		context.setMousePoint(new Point2D(x, y));
		context.changeState(new PolygonEditionClicked(points));
	}
	
}
