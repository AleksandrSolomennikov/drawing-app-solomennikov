package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;

public class PolygonEditionClicked implements ContextState{
	private final Point2D pointClicked;
	
	public PolygonEditionClicked(Point2D pointClicked) {
		this.pointClicked = pointClicked;
	}
	
	public void paint(CanvasControllerContext context, CanvasView view) {
	
	}
	
	public void actionOnLeftMousePressed(CanvasControllerContext context, double x, double y) {
	
	}
	
	public void actionOnLeftMouseReleased(CanvasControllerContext context, double x, double y) {
	
	}
	
	public void actionOnRightMousePressed(CanvasControllerContext context, double x, double y) {
	
	}
	
	public void actionOnRightMouseReleased(CanvasControllerContext context, double x, double y) {
	
	}
	
	public void actionOnMouseMoved(CanvasControllerContext context, double x, double y) {
	
	}
	
	
}
