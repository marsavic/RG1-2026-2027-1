package topic8_bezier_curves;

import javafx.scene.paint.Color;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetBoolean;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetInteger;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetVector;
import xyz.marsavic.geometry.Vector;

import static xyz.marsavic.geometry.Vector.*;


public class Bezier3_Cubic implements Drawing {
	
	@GadgetAnimation(p = 0, q = 1, speed = 0.2)
	double t = 0.0;
	
	
	@GadgetVector
	Vector p0 = xy(-310, -100);

	@GadgetVector
	Vector p1 = xy(-110,  230);
	
	@GadgetVector
	Vector p2 = xy( 180, -250);

	@GadgetVector
	Vector p3 = xy( 320, 200);
	
	@GadgetBoolean
	boolean drawConstruction = false;
	
	@GadgetBoolean
	boolean drawCurve = true;

	@GadgetBoolean
	boolean drawDots = false;
	
	@GadgetInteger
	int n = 64;
	
	double r = 6;
	

	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.gray(0.125));
		
		view.setLineWidth(2.0);
		
		if (drawCurve) {
			view.setStroke(Color.WHITE);
			view.beginPath();
			view.moveTo(p0);
			view.curveCubicTo(p1, p2, p3);
			view.stroke();
		}

		if (drawDots) {
			view.setFill(Color.hsb(0, 0, 1, 0.5));
			for (int i = 0; i <= n; i++) {
				double u = 1.0 * i / n;
				Vector p01 = lerp(p0, p1, u);
				Vector p12 = lerp(p1, p2, u);
				Vector p23 = lerp(p2, p3, u);
				
				Vector p012 = lerp(p01, p12, u);
				Vector p123 = lerp(p12, p23, u);
				
				Vector p0123 = lerp(p012, p123, u);
				view.fillCircleCentered(p0123, r/2);
			}
		}

		Vector p01 = lerp(p0, p1, t);
		Vector p12 = lerp(p1, p2, t);		
		Vector p23 = lerp(p2, p3, t);
		
		Vector p012 = lerp(p01, p12, t);
		Vector p123 = lerp(p12, p23, t);
		
		Vector p0123 = lerp(p012, p123, t);

		view.setFill(Color.hsb(240, 0.6, 1));
		view.fillCircleCentered(p0, r);
		view.fillCircleCentered(p1, r);
		view.fillCircleCentered(p2, r);
		view.fillCircleCentered(p3, r);

		if (drawConstruction) {
			view.setStroke(Color.hsb(240, 0.6, 1));
			view.strokePolyline(p0, p1, p2, p3);
			
			view.setStroke(Color.hsb(120, 0.6, 1));
			view.setFill  (Color.hsb(120, 0.6, 1));
			view.strokePolyline(p01, p12, p23);
			view.fillCircleCentered(p01, r);
			view.fillCircleCentered(p12, r);
			view.fillCircleCentered(p23, r);
			
			view.setStroke(Color.hsb(0, 0.6, 1));
			view.setFill  (Color.hsb(0, 0.6, 1));
			view.strokePolyline(p012, p123);
			view.fillCircleCentered(p012, r);
			view.fillCircleCentered(p123, r);
		}
		
		view.setFill  (Color.hsb(0, 0, 1));
		view.fillCircleCentered(p0123, r);
	}
	
	
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 600);
	}
	
}
