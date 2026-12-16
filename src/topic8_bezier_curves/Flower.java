package topic8_bezier_curves;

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


public class Flower implements Drawing {
	
	@GadgetAnimation(start = true)
	double time = 0.0;
	
	Vector o  = xy( 0, -200);          // Koren cveta
	
	// levi list
	Vector ll1 = xy(-150, -100);          // leva ivica - kontrolna tačka 1
	Vector ll2 = xy(-100,    0);          // leva ivica - kontrolna tačka 2
	Vector l   = xy(-150,  100);          // vrh levog lista
	Vector lr1 = xy(-100,   50);          // desna ivica - kontrolna tačka 1
	Vector lr2 = xy(   0, -100);          // desna ivica - kontrolna tačka 2
	
	// stabljika
	Vector s1 = xy(   0,    0);           // kontrolna tačka 1
	Vector s2 = xy( 100,  100);           // kontrolna tačka 2

	// desni list
	Vector rl1 = xy(   0, -100);          // leva ivica - kontrolna tačka 1
	Vector rl2 = xy( 200, -100);          // leva ivica - kontrolna tačka 2
	Vector r   = xy( 250,    0);          // vrh levog lista
	Vector rr1 = xy( 250, -100);          // desna ivica - kontrolna tačka 1
	Vector rr2 = xy( 100, -200);          // desna ivica - kontrolna tačka 2
	
	// cvet
	@GadgetDouble(p = 0, q = 100)
	double rDisk  = 35;                   // poluprečnik
	
	@GadgetDouble(p = 0, q = 200)
	double lPetal = 100;                  // dužina latice
	
	@GadgetInteger
	int nPetals = 5;                      // broj latica
	
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.gray(0.125));
		
		// levi list
		
		view.beginPath();
		view.moveTo(o);
		view.curveCubicTo(ll1, ll2, l.add(polar(20, -0.36 * time)));
		view.curveCubicTo(lr1, lr2, o);
		
		view.setFill(Color.hsb(110, 0.8, 0.6));
		view.fill();

		// stabljika
		
		Vector c = s2.add(polar(30, 0.43 * time));
		
		view.beginPath();
		view.moveTo(o);
		view.curveQuadraticTo(s1, c);
		
		view.setLineWidth(12);
		view.setStroke(Color.hsb(110, 0.8, 0.5));
		view.stroke();
		
		// desni list
		
		view.beginPath();
		view.moveTo(o);
		view.curveCubicTo(rl1, rl2, r.add(polar(20, 0.27 * time)));
		view.curveCubicTo(rr1, rr2, o);
		
		view.setFill(Color.hsb(110, 0.8, 0.6));
		view.fill();


		// latice
		
		for (int i = 0; i < nPetals; i++) {
			Vector p0 = polar(rDisk         , (i + 0.0) / nPetals).add(c);
			Vector p1 = polar(rDisk + lPetal, (i + 0.0) / nPetals).add(c);
			Vector p2 = polar(rDisk + lPetal, (i + 1.0) / nPetals).add(c);
			Vector p3 = polar(rDisk         , (i + 1.0) / nPetals).add(c);
			
			view.beginPath();
			view.moveTo(p0);
			view.curveCubicTo(p1, p2, p3);
			view.setFill(Color.hsb(300, 0.3, 0.6));
			view.fill();
		}		

		// centar cveta
		
		view.setFill(Color.hsb(50, 0.6, 0.9));
		view.fillCircleCentered(c, rDisk);
	}
	
	
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(600, 600);
	}
	
}
