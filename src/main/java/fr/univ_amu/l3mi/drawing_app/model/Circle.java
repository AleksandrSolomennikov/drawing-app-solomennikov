package fr.univ_amu.l3mi.drawing_app.model;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

public class Circle extends AbstractShape{
	private final Point2D center;
	private final double radius;
	
	@Override
	public <R> R accept(ShapeVisitor<R> visitor) {
		return visitor.visit(this);
	}
	
	
	public Circle(Point2D center, Point2D onCircle, Color fillColor, Color strokeColor, double strokeWidth) {
		super(fillColor, strokeColor, strokeWidth);
		this.center = center;
		this.radius = Math.sqrt(Math.pow(center.getX() - onCircle.getX(), 2) + Math.pow(center.getY() - onCircle.getY(), 2));
		
		addPoints(center, onCircle);
	}
	
	public Point2D getCenter() {
		return center;
	}
	
	public double getRadius() {
		return radius;
	}
	
	@Override
	public boolean contains(Point2D point) {
		boolean xCheck = point.getX() >= center.getX() - radius &&
						point.getX() <= center.getX() + radius;
		
		boolean yCheck = point.getY() >= center.getY() - radius &&
						point.getY() <= center.getY() + radius;
		
		return xCheck && yCheck;
	}
}
