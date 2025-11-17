package fr.univ_amu.l3mi.drawing_app.model.file;

import fr.univ_amu.l3mi.drawing_app.model.Shape;

public interface ShapeSerializer<S extends Shape> {
	String getCode();
	String serialize(S shape);
	S deserialize(String[] tokens);
}
