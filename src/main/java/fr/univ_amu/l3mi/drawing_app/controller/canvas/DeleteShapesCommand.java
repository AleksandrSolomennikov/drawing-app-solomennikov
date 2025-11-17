package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.model.Shape;

import java.util.List;

public class DeleteShapesCommand implements ShapesCommand {
	private final List<Shape> deletedShapes;
	
	public DeleteShapesCommand(List<Shape> deletedShapes) {
		this.deletedShapes = deletedShapes;
	}
	
	
	public void execute(CanvasControllerContext context) {
		/*for (Shape shape : deletedShapes) {
			context.remove(shape);
		}*/
		
		context.remove(deletedShapes.getLast());
	}
	
	public void unexecute(CanvasControllerContext context) {
		/*for (Shape shape : deletedShapes) {
			context.addShape(shape);
		}*/
		
		
		context.addShape(deletedShapes.getLast());
	}
}
