package topic7_animation;

import javafx.scene.paint.Color;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetDouble;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetInteger;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.utils.Numeric;


public class Waiting1 implements Drawing {
	@GadgetAnimation(start = true)
	double time = 0.0;
	
	@GadgetInteger
	int n = 9;
	
	@GadgetDouble(p = 0, q = 100)
	double rDist = 30.0;
	
	@GadgetDouble(p = 0, q = 20)
	double rCirc = 8.0;
	
	@GadgetDouble(p = -0.5, q = 0.5)
	double rotationalSpeed = -0.07;
	
	@GadgetDouble(p = -0.5, q = 0.5)
	double stepTime = 0.08;
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.gray(0.25));
		
		for (int i = 0; i < n; i++) {
			Vector c = Vector.polar(rDist, 1.0*i/n + rotationalSpeed*time);
			
			double k = 1 - Numeric.mod(time / stepTime - i, n) / n;
			view.setFill(Color.gray(1, k));
			view.fillCircleCentered(c, rCirc);
		}
	}
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 300);
	}
	
}
