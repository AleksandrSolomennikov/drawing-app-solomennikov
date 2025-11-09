package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;

public class ViewerMode implements ContextState{
	@Override
	public void actionOnRightMousePressed(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	@Override
	public void actionOnRightMouseReleased(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	@Override
	public void paint(CanvasControllerContext context, CanvasView view) {
		
		//context.switchToViewerMode();
		//context.paint(view);
	}
	
	@Override
	public void actionOnLeftMousePressed(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	@Override
	public void actionOnLeftMouseReleased(CanvasControllerContext context, double x, double y) {
		// nothing
	}
	
	@Override
	public void actionOnMouseMoved(CanvasControllerContext context, double x, double y) {
		context.setMousePoint(new Point2D(x, y));
		context.getShapeCanvasController().repaint();
	}
}
