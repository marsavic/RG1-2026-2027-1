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

import static xyz.marsavic.geometry.Vector.*;


public class WeirdMoves implements Drawing {
	
	@GadgetAnimation(start = true)
	double time = 0.0;

	@GadgetDouble(p = -1, q = 1)
	double omega = 0.2;                 // Ugaona brzina [turn/s]
	
	@GadgetDouble(p = 0, q = 300)
	double r = 200.0;

	@GadgetInteger
	int n = 5;
	
	

	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.hsb(0, 0, 0.1));
		
		
		double theta = omega * time;          // Ugao temena 0 
		
		Vector[] p = new Vector[n];
		Vector[] q = new Vector[n];
		for (int i = 0; i < n; i++) {
			double phi = theta + 1.0 * i / n;
			p[i] = polar(r, phi);
			q[i] = polar(r, -phi);
		}
		
		view.setFill(Color.hsb(240, 0.7, 0.8));
		view.fillPolygon(p);
		view.fillPolygon(q);
	}		
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 800);
	}
	
}
