package fr.univ_amu.l3mi.drawing_app.model.file;

import fr.univ_amu.l3mi.drawing_app.model.Rectangle;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

public class RectangleSerializer implements ShapeSerializer<Rectangle> {
	private static RectangleSerializer instance;
	
	private RectangleSerializer() {}
	
	public static RectangleSerializer getInstance() {
		if (instance == null) {
			instance = new RectangleSerializer();
		}
		return instance;
	}
	
	
	public String getCode() {
		return "Rectangle";
	}
	
	public String serialize(Rectangle r) {
		return "Rectangle " + r.getPoint(0).getX() + " " + r.getPoint(0).getY()
			+ " " + r.getPoint(1).getX() + " " + r.getPoint(1).getY()  + " "
			+ r.getFillColor() + " " + r.getStrokeColor()
			+ " " + r.getStrokeWidth();
	}
	
	public Rectangle deserialize(String[] tokens) {
		double x1 = Double.parseDouble(tokens[1]);
		double y1 = Double.parseDouble(tokens[2]);
		double x2 = Double.parseDouble(tokens[3]);
		double y2 = Double.parseDouble(tokens[4]);
		Point2D corner1 = new Point2D(x1, y1);
		Point2D corner2 = new Point2D(x2, y2);
		Color fillColor = Color.web(tokens[5]);
		Color strokeColor = Color.web(tokens[6]);
		double strokeWidth = Double.parseDouble(tokens[7]);
		return new Rectangle(corner1, corner2, fillColor, strokeColor, strokeWidth);
	}
}
