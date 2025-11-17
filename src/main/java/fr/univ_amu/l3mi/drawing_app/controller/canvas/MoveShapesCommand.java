package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.model.Shape;

import java.util.List;

public class MoveShapesCommand implements ShapesCommand {
	private final List<Shape> movedShapes;
	private double dx;
	private double dy;
	
	public MoveShapesCommand(List<Shape> movedShapes, double dx, double dy) {
		this.movedShapes = movedShapes;
		this.dx = dx;
		this.dy = dy;
	}
	
	public void execute(CanvasControllerContext context) {
		/*for (Shape shape : movedShapes) {
			shape.translate(dx, dy);
		}*/
		
		Shape topShape = movedShapes.getLast();
		topShape.translate(dx, dy);
		context.addShape(topShape);
	}
	
	public void unexecute(CanvasControllerContext context) {
		/*for (Shape shape : movedShapes) {
			shape.translate(-dx, -dy);
		}*/
		Shape topShape = movedShapes.getLast();
		//context.remove(topShape);
		topShape.translate(-dx, -dy);
		//context.addShape(topShape);
	}
}
