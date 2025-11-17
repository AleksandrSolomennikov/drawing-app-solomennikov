package fr.univ_amu.l3mi.drawing_app.controller.canvas;

import fr.univ_amu.l3mi.drawing_app.model.Shape;
import fr.univ_amu.l3mi.drawing_app.view.CanvasView;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public class CanvasControllerContext implements PencilValues {
    private Point2D mousePoint;
    private final ShapeCanvasController shapeCanvasController;
    private ContextState state = new ViewerMode();
    
    private final List<ShapesCommand> commands = new ArrayList<>();
    private int undoDepth = 0;

    public CanvasControllerContext(ShapeCanvasController shapeCanvasController) {
        this.shapeCanvasController = shapeCanvasController;
    }
    
    public void changeState(ContextState state) {
        this.state = state;
    }
    
    public ShapeCanvasController getShapeCanvasController() {
        return shapeCanvasController;
    }

    public void actionOnLeftMousePressed(double x, double y) {
        state.actionOnLeftMousePressed(this, x, y);
    }

    public void actionOnLeftMouseReleased(double x, double y) {
        state.actionOnLeftMouseReleased(this, x, y);
    }
    
    public void actionOnRightMousePressed(double x, double y) {
        state.actionOnRightMousePressed(this, x, y);
    }
    
    public void actionOnRightMouseReleased(double x, double y) {
        state.actionOnRightMouseReleased(this, x, y);
    }

    public void actionOnMouseMoved(double x, double y) {
        state.actionOnMouseMoved(this, x, y);
    }
    
    public void paint(CanvasView view){
        state.paint(this, view);
    }

    public Point2D getMousePoint() {
        return mousePoint;
    }

    public void setMousePoint(Point2D mousePoint) {
        this.mousePoint = mousePoint;
    }
    
    public void switchToRectangleEdition(){
        changeState(new RectangleEdition());
    }
    
    public void switchToViewerMode(){
        changeState(new ViewerMode());
    }

    public void switchToMoveMode() {
        changeState(new MoveMode());
    }

    public void switchToCircleEdition() {
        changeState(new CircleEdition());
    }

    public void switchToPolygonEdition() {
        changeState(new PolygonEdition());
    }

    public void switchToDeleteMode() {
        changeState(new DeleteMode());
    }

    public void redo() {
        if (undoDepth > 0) {
            commands.get(commands.size() - undoDepth).execute(this);
            undoDepth--;
            System.out.println("Current undo depth is " + undoDepth);
        }
    }

    public void undo() {
        if (undoDepth < commands.size()) {
            undoDepth++;
            commands.get(commands.size() - undoDepth).unexecute(this);
            System.out.println("Current undo depth is " + undoDepth);
        }
    }
    
    public void clearHistory() {
        commands.clear();
        undoDepth = 0;
    }
    
    public void applyCommand(ShapesCommand command) {
        commands.add(command);
        command.execute(this);
    }

    public void switchToMode(Mode mode) {
        mode.switchMode(this);
        repaint();
    }

    @Override
    public Color getStrokeColor() {
        return shapeCanvasController.getStrokeColor();
    }

    @Override
    public Color getFillColor() {
        return shapeCanvasController.getFillColor();
    }

    @Override
    public double getStrokeWidth() {
        return shapeCanvasController.getStrokeWidth();
    }

    public void addShape(Shape shape) {
        shapeCanvasController.addShape(shape);
    }
    public void repaint(){
        shapeCanvasController.repaint();
    }
    
    public List<Shape> shapesContaining(Point2D point) {
        return shapeCanvasController.shapesContaining(point);
    }
    
    public void remove(Shape shape) {
        shapeCanvasController.remove(shape);
    }
    
    public void strokeCross(CanvasView view, int crossStrokeWidth){
        Point2D p1 = getMousePoint().add(new Point2D(10,0));
        Point2D p2 = getMousePoint().add(new Point2D(-10,0));
        view.drawLine(p1, p2, Color.BLACK, crossStrokeWidth);
        Point2D p3 = getMousePoint().add(new Point2D(0,10));
        Point2D p4 = getMousePoint().add(new Point2D(0,-10));
        view.drawLine(p3, p4, Color.BLACK, crossStrokeWidth);
    }
}



