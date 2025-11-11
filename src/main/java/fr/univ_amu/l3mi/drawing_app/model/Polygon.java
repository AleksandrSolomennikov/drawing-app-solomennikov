package fr.univ_amu.l3mi.drawing_app.model;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public class Polygon extends AbstractShape{
	
	public <R> R accept(ShapeVisitor<R> visitor) {
		return visitor.visit(this);
	}
	
	public Polygon(List<Point2D> points, Color fillColor, Color strokeColor, double strokeWidth) {
		super(fillColor, strokeColor, strokeWidth);
		addPoints(points);
	}
	
	public List<Point2D> getPoints() {
		int nbPoints = getPointsCount();
		List<Point2D> points = new ArrayList<>();
		for (int i = 0; i < nbPoints; i++) {
			points.add(getPoint(i));
		}
		
		return points;
	}
	
	@Override
	public boolean contains(Point2D point) {
		javafx.scene.shape.Polygon polygon = new javafx.scene.shape.Polygon();
		
		for (Point2D element : getPoints()) {
			double x = element.getX();
			double y = element.getY();
			polygon.getPoints().add(x);
			polygon.getPoints().add(y);
		}
		
		return polygon.contains(point);
	}
}
