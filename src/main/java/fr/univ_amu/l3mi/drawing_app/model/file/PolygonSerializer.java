package fr.univ_amu.l3mi.drawing_app.model.file;

import fr.univ_amu.l3mi.drawing_app.model.Polygon;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public class PolygonSerializer implements ShapeSerializer<Polygon> {
	private static PolygonSerializer instance;
	
	private PolygonSerializer() {}
	
	public static PolygonSerializer getInstance() {
		if (instance == null) {
			instance = new PolygonSerializer();
		}
		return instance;
	}
	
	public String getCode() {
		return "Polygon";
	}
	
	public String serialize(Polygon p) {
		StringBuilder str = new StringBuilder();
		str.append("Polygon ");
		for (Point2D point : p.getPoints()) {
			str.append(point.getX());
			str.append(" ");
			str.append(point.getY());
			str.append(" ");
		}
		str.append(p.getFillColor());
		str.append(" ");
		str.append(p.getStrokeColor());
		str.append(" ");
		str.append(p.getStrokeWidth());
		return str.toString();
	}
	
	public Polygon deserialize(String[] tokens) {
		List<Point2D> points = new ArrayList<>();
		
		for (int i = 1; i < tokens.length - 3; i += 2) {
			double x = Double.parseDouble(tokens[i]);
			double y = Double.parseDouble(tokens[i+1]);
			points.add(new Point2D(x, y));
		}
		
		Color fillColor = Color.web(tokens[tokens.length - 3]);
		Color strokeColor = Color.web(tokens[tokens.length - 2]);
		double strokeWidth = Double.parseDouble(tokens[tokens.length - 1]);
		return new Polygon(points, fillColor, strokeColor, strokeWidth);
	}
}
