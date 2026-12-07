package topic7_animation;

import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineJoin;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetDouble;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetVector;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.utils.Numeric;

import static xyz.marsavic.geometry.Vector.*;


public class Triangle implements Drawing {
	
	@GadgetAnimation
	double time = 0.0;

	@GadgetVector
	Vector p0 = xy(-200, -200);

	@GadgetVector
	Vector p1 = xy(300, -100);
	
	@GadgetVector
	Vector p2 = xy(100, 200);
	
	@GadgetDouble(p = 0, q = 1000)
	double speed = 300;                                 // Brzina kretanja loptice (u pikselima po sekundi).
	
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.gray(0.125));
		
	}
	
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 800);
	}
	
}




