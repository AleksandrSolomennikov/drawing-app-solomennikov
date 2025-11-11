package fr.univ_amu.l3mi.drawing_app.model.file;

import fr.univ_amu.l3mi.drawing_app.model.*;
import javafx.geometry.Point2D;

import java.io.BufferedWriter;
import java.io.IOException;

public class ShapeFileWriterVisitor implements ShapeVisitor<String>, ShapeFileWriter {

    @Override
    public void writeShapes(ShapeContainer shapeContainer, BufferedWriter writer) throws IOException {
        writer.write("Width " + shapeContainer.getWidth() + "\n");
        writer.write("Height " + shapeContainer.getHeight() + "\n");
        for (Shape shape : shapeContainer.getShapes()) {
            writer.write(shape.accept(this)+"\n");
        }
    }

    @Override
    public String visit(Rectangle r) {
        return "Rectangle " + r.getPoint(0).getX() + " " + r.getPoint(0).getY()
                + " " + r.getPoint(1).getX() + " " + r.getPoint(1).getY()  + " "
                + r.getFillColor() + " " + r.getStrokeColor()
                + " " + r.getStrokeWidth();
    }
    
    @Override
    public String visit(Circle c) {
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
        
        /*"Circle " + c.getPoint(0).getX() + " " + c.getPoint(0).getY()
            + " " + c.getPoint(1).getX() + " " + c.getPoint(1).getY()
            + " " + c.getFillColor() + " "*/
        
        return str.toString();
    }
    
    @Override
    public String visit(Polygon p) {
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
}
