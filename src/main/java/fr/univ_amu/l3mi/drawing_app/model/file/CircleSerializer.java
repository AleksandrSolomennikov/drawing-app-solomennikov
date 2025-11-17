package fr.univ_amu.l3mi.drawing_app.model.file;

import fr.univ_amu.l3mi.drawing_app.model.Circle;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

public class CircleSerializer implements ShapeSerializer<Circle> {
	private static CircleSerializer instance;
	
	private CircleSerializer() {}
	
	public static CircleSerializer getInstance() {
		if (instance == null) {
			instance = new CircleSerializer();
		}
		return instance;
	}
	
	public String getCode() {
		return "Circle";
	}
	
	public String serialize(Circle c) {
		StringBuilder str = new StringBuilder();
		str.append("Circle ");
		str.append(c.getPoint(0).getX());
		str.append(" ");
		str.append(c.getPoint(0).getY());
		str.append(" ");
		str.append(c.getRadius());
		str.append(" ");
		str.append(c.getFillColor());
		str.append(" ");
		str.append(c.getStrokeColor());
		str.append(" ");
		str.append(c.getStrokeWidth());
		
		
		return str.toString();
	}
	
	public Circle deserialize(String[] tokens) {
		double x1 = Double.parseDouble(tokens[1]);
		double y1 = Double.parseDouble(tokens[2]);
		double radius = Double.parseDouble(tokens[3]);
		Point2D center = new Point2D(x1, y1);
		Point2D onCircle = new Point2D(x1 + radius, y1);
		Color fillColor = Color.web(tokens[4]);
		Color strokeColor = Color.web(tokens[5]);
		double strokeWidth = Double.parseDouble(tokens[6]);
		return new Circle(center, onCircle, fillColor, strokeColor, strokeWidth);
	}
}
