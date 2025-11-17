package fr.univ_amu.l3mi.drawing_app.model;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

public class Circle extends AbstractShape{
	private final double radius;
	
	@Override
	public <R> R accept(ShapeVisitor<R> visitor) {
		return visitor.visit(this);
	}
	
	
	public Circle(Point2D center, Point2D onCircle, Color fillColor, Color strokeColor, double strokeWidth) {
		super(fillColor, strokeColor, strokeWidth);
		this.radius = Math.sqrt(Math.pow(center.getX() - onCircle.getX(), 2)
			+ Math.pow(center.getY() - onCircle.getY(), 2));
		
		addPoints(center);
	}
	
	public Point2D getCenter() {
		return getPoint(0);
	}
	
	public double getRadius() {
		return radius;
	}
	
	@Override
	public boolean contains(Point2D point) {
		boolean xCheck = point.getX() >= getPoint(0).getX() - radius &&
						point.getX() <= getPoint(0).getX() + radius;
		
		boolean yCheck = point.getY() >= getPoint(0).getY() - radius &&
						point.getY() <= getPoint(0).getY() + radius;
		
		return xCheck && yCheck;
	}
}
