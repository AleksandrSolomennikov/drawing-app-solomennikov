package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.model.Shape;

public class AddShapeCommand implements ShapesCommand{
	private final Shape shape;
	
	public AddShapeCommand(Shape shape) {
		this.shape = shape;
	}
	
	
	public void execute(CanvasControllerContext context) {
		context.addShape(shape);
	}
	
	public void unexecute(CanvasControllerContext context) {
		context.remove(shape);
	}
}
