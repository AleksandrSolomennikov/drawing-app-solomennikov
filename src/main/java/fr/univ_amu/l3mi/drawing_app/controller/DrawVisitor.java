package fr.univ_amu.l3mi.drawing_app.controller;

import fr.univ_amu.l3mi.drawing_app.model.*;
import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

import java.util.List;

public class DrawVisitor implements ShapeVisitor<Void> {
    protected final CanvasView view;

    public void drawShapes(List<Shape> shapes) {
        shapes.forEach(this::visit);
    }

    public DrawVisitor(CanvasView view) {
        this.view = view;
    }

    @Override
    public Void visit(Rectangle rectangle) {
        Point2D topLeftCorner = rectangle.getTopLeftCorner();
        double width = rectangle.getWidth();
        double height = rectangle.getHeight();
        Color fillColor = rectangle.getFillColor();
        Color strokeColor = rectangle.getStrokeColor();
        view.drawRectangle(topLeftCorner, width, height, fillColor, strokeColor, rectangle.getStrokeWidth());
        return null;
    }
    
    @Override
    public Void visit(Circle circle) {
        view.drawCircle(circle.getCenter(), circle.getRadius(), circle.getFillColor(), circle.getStrokeColor(), circle.getStrokeWidth());
        return null;
    }
    
    @Override
    public Void visit(Polygon polygon) {
        if (polygon.getPointsCount() == 2) {
            view.drawLine(polygon.getPoint(0), polygon.getPoint(1), polygon.getStrokeColor(), polygon.getStrokeWidth());
            return null;
        }
        Point2D[] points = new Point2D[polygon.getPointsCount()];
        for (int i = 0; i < points.length; i++) {
            points[i] = polygon.getPoint(i);
        }
        view.drawPolygon(points, polygon.getFillColor(), polygon.getStrokeColor(), polygon.getStrokeWidth());
        return null;
    }

    private void visit(Shape shape) {
        shape.accept(this);
    }
    
    public void drawShape(Shape shape) {
        shape.accept(this);
    }
}
