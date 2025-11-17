package fr.univ_amu.l3mi.drawing_app.model.file;

import fr.univ_amu.l3mi.drawing_app.model.*;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SerializerShapeFileReader implements ShapeFileReader {

    public static final int DEFAULT_WIDTH = 1000;
    public static final int DEFAULT_HEIGHT = 1000;
    
    private final Map<String, ShapeSerializer<? extends Shape>> shapeSerializersByCode;

    public SerializerShapeFileReader() {
        shapeSerializersByCode = new HashMap<>();
        addShapeSerializer(CircleSerializer.getInstance());
        addShapeSerializer(RectangleSerializer.getInstance());
        addShapeSerializer(PolygonSerializer.getInstance());
        
    }
    
    private void addShapeSerializer(ShapeSerializer<? extends Shape> serializer) {
        shapeSerializersByCode.put(serializer.getCode(), serializer);
    }
    
    private ShapeSerializer<? extends Shape> getShapeSerializerByCode(String code) {
        return shapeSerializersByCode.get(code);
    }
    
    
    @Override
    public void readShapes(ShapeContainer shapeContainer, BufferedReader reader) throws IOException {
        shapeContainer.clear();
        double width = DEFAULT_WIDTH;
        double height = DEFAULT_HEIGHT;
        int lineNumber = 0;

        for (String line = reader.readLine(); line != null; line = reader.readLine()){
            String[] tokens = line.split(" ");
            switch (tokens[0]){
                case "Width" -> width = Double.parseDouble(tokens[1]);
                case "Height" -> height = Double.parseDouble(tokens[1]);
                default -> {
                    ShapeSerializer<? extends Shape> serializer = getShapeSerializerByCode(tokens[0]);
                    if (serializer != null) {
                        shapeContainer.addShape(serializer.deserialize(tokens));
                    }
                    else {
                        throw new IOException("Parse error line " + lineNumber);
                    }
                }
            }
            lineNumber++;
        }
        shapeContainer.setWidth(width);
        shapeContainer.setHeight(height);
    }
}
