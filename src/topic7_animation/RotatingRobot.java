package topic7_animation;

import javafx.scene.paint.Color;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetDouble;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetVector;
import xyz.marsavic.geometry.Vector;

import static xyz.marsavic.geometry.Vector.*;


public class RotatingRobot implements Drawing {
	
	@GadgetAnimation(start = true)
	double time = 0.0;
	
	double l1 = 150.0;                // Dužine duži
	double l2 =  80.0;
	double l3 =  45.0;
	

	@GadgetDouble(p = -2, q = 2)
	double omega1 =  0.27;            // Ugaone brzine u obrtima po sekundi

	@GadgetDouble(p = -2, q = 2)
	double omega2 = -0.51;

	@GadgetDouble(p = -2, q = 2)
	double omega3 =  0.88;

	
	@GadgetVector
	Vector p0 = ZERO;                 // Centar početnog kruga
	
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.hsb(0, 0.0, 0.2));
		
		double theta1 = omega1 * time;   // Uglovi na kojima se nalaze krugovi u trenutku time
		double theta2 = omega2 * time;
		double theta3 = omega3 * time;

		Vector p1 = p0.add(polar(l1, theta1));         // Položaj svakog od krugova
		Vector p2 = p1.add(polar(l2, theta2));
		Vector p3 = p2.add(polar(l3, theta3));
		
		double r = 10;
	
		view.setLineWidth(5);
		view.setStroke(Color.hsb(0, 0, 1));
		view.strokeLineSegment(p0, p1);
		view.strokeLineSegment(p1, p2);
		view.strokeLineSegment(p2, p3);
		
		view.setFill(Color.hsb(0, 0.0, 0.5));
		view.fillCircleCentered(p0, r);
		
		view.setFill(Color.hsb(0, 0.5, 0.9));
		view.fillCircleCentered(p1, r);
		
		view.setFill(Color.hsb(120, 0.5, 0.9));
		view.fillCircleCentered(p2, r);

		view.setFill(Color.hsb(240, 0.5, 0.9));
		view.fillCircleCentered(p3, r);
	}


	public static void main(String[] args) {
		DrawingApplication.launch(600, 600);
	}
}

