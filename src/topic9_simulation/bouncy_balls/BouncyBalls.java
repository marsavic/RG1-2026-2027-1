package topic9_simulation.bouncy_balls;

import javafx.scene.paint.Color;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetBoolean;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.random.sampling.Sampler;

import java.util.ArrayList;
import java.util.List;

import static xyz.marsavic.geometry.Vector.*;


public class BouncyBalls implements Drawing {
	static final Sampler sampler = new Sampler(0xB237D6234E6DB5A0L);
	
	// Donji levi ugao i dimenzije pravougaonika u kome će loptice biti generisane.
	// Pod je definisan pravom koja prolazi kroz donju stranicu tog pravougaonika. 
	final Vector areaP = xy(-300, -200);
	final Vector areaD = xy( 600,  400);
	
	double r = 10;                     // Poluprečnik loptice
	Vector g = xy(0, -500);            // Gravitacija

	
	@GadgetAnimation
	double time = 0.0;
	
	@GadgetBoolean
	boolean showVelocities = false;
	
	
	int nBalls = 40;     // Ukupan broj loptica
	List<Ball> balls;
	
	
	
	{
		// Inicijalizacija. Postavljamo loptice u slučajno izabrane tačke unutar zadatog pravougaonika

		balls = new ArrayList<>();
		for (int i = 0; i < nBalls; i++) {
			balls.add(
					new Ball_Formula(
//					new Ball_Events(
//					new Ball_Ticks(
							sampler.randomInBox(areaD),              // Položaj
							sampler.randomGaussian(40),              // Početna brzina
							g,                                      // Ubrzanje
							Color.hsb(360.0 * i / nBalls, 0.7, 0.9) // Boja
					)
			);
		}
	}
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.gray(0.125));
		
		// Pod
		
		view.setFill(Color.gray(0.1875));
		Vector ll = xy(view.corner(0).x(), areaP.y() - r);
		view.fillBox(ll, view.diagonal(0).inversedY());		
		
		// Loptice

		view.setStroke(Color.WHITE);
		for (Ball ball : balls) {
			Vector p = areaP.add(ball.getPosition(time));
			Vector v = ball.getVelocity(time);
			
			view.setFill(ball.getColor());
			view.fillCircleCentered(p, r);
			if (showVelocities) {
				DrawingUtils.drawArrow(view, p, v.mul(0.1));
			}
		}
	}
	
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 600);
	}
	
}
