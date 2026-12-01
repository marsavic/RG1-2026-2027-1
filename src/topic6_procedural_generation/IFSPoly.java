package topic6_procedural_generation;

import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetInteger;
import xyz.marsavic.geometry.Transformation;
import xyz.marsavic.geometry.Vector;

import static xyz.marsavic.geometry.Vector.*;


public class IFSPoly implements Drawing {
	
	@GadgetInteger(min = 0)
	int nLevels = 5;
	
	@GadgetInteger(min = 1)
	int n = 5;
	
	double r = 100;
	
	
	
	private void drawSymbol(View view) {
		
	}
	
	
	private void drawIFS(View view) {
		
		
		drawSymbol(view);
	}
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.gray(0));
		drawIFS(view);
	}
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 800);
	}
	
}
