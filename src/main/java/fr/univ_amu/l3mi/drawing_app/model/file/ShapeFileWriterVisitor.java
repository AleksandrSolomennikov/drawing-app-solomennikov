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
        return RectangleSerializer.getInstance().serialize(r);
    }
    
    @Override
    public String visit(Circle c) {
        return CircleSerializer.getInstance().serialize(c);
    }
    
    @Override
    public String visit(Polygon p) {
        return PolygonSerializer.getInstance().serialize(p);
    }
}
