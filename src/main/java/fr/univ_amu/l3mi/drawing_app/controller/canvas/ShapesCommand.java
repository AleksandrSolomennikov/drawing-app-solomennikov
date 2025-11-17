package fr.univ_amu.l3mi.drawing_app.controller.canvas;

public interface ShapesCommand {
	void execute(CanvasControllerContext context);
	void unexecute(CanvasControllerContext context);
}
