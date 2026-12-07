package topic7_animation;

import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.StrokeLineCap;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetDouble;
import xyz.marsavic.utils.Numeric;

import static xyz.marsavic.geometry.Vector.*;


public class Waiting2 implements Drawing {
	@GadgetAnimation(start = true)
	double time = 0.0;
	
	@GadgetDouble(p = 0, q = 100)
	double r = 30.0;
	
	@GadgetDouble(p = 0, q = 20)
	double width = 8.0;
	
	@GadgetDouble(p = -4, q = 4)
	double rotationalSpeed = 0.91;

	@GadgetDouble(p = 0, q = 4)
	double oscillationFrequency = 0.56;

	@GadgetDouble(p = 0, q = 1)
	double alpha = 0.84;
	
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.gray(0.25));
		
		// dužina luka u turn-ovima
		
		// početak luka u turn-ovima
		
		
	}
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 300);
	}
	
}



