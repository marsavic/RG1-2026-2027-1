package topic7_animation;

import javafx.scene.paint.Color;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetVector;
import xyz.marsavic.geometry.Vector;

import static xyz.marsavic.geometry.Vector.*;


public class ProjectileMotion implements Drawing {
	
	@GadgetAnimation(p = 0, q = 5)
	double t = 0.0;
	
	@GadgetVector
	Vector p0 = xy(-250, -150);            // Položaj u trenutku t = 0.

	@GadgetVector
	Vector v0 = xy(150, 400);              // Brzina u trenutku t = 0.
	
	@GadgetVector
	Vector a = xy(0, -200);                // Ubrzanje (konstantno)
	
	
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.gray(0.125));
		
		Vector p = a.mul(t*t/2).add(v0.mul(t)).add(p0);     // Položaj u trenutku t
		Vector v = v0.add(a.mul(t));                        // Brzina u trenutku t
		
		view.setStroke(Color.CHARTREUSE);
		DrawingUtils.drawArrow(view, p, v);
		
		view.setStroke(Color.DARKSALMON);
		DrawingUtils.drawArrow(view, p, a);
		
		view.setFill(Color.GHOSTWHITE);
		view.fillCircleCentered(p, 6);
	}
	
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 800);
	}
	
}
