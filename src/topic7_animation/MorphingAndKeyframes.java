package topic7_animation;

import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetBoolean;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetInteger;
import xyz.marsavic.geometry.Box;
import xyz.marsavic.geometry.Polygon;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.random.sampling.Sampler;

import static xyz.marsavic.geometry.Vector.*;


public class MorphingAndKeyframes implements Drawing {
	static final Sampler sampler = new Sampler();
	

	final Vector fieldP = xy(-400, -300);            // Donje levo teme pravougaonika u kome se svi poligoni nalaze.
	final Vector fieldD = xy( 800,  600);            // Dijagonala pravougaonika u kome se svi poligoni nalaz.
	
	final int maxNVertices = 100;                    // Maksimalan broj temena poligona.
	final int maxNKeyframes = 100;                   // Maksimalan broj keyframe-ova.

	final double stateDuration = 1.0;                // Trajanje jednog stanja (vreme između dva keyframe-a).
	
	Vector[][] polygons;                             // polygons[k][i] = i-ti čvor k-tog poligona
	double[] hues;                                   // hues[k] = hue k-tog poligona

	

	@GadgetAnimation(start = true)
	double time = 0.0;

	@GadgetBoolean
	boolean showKeyframes = true;

	@GadgetInteger(min = 3, max = maxNVertices)
	int nVertices = 3;
	
	@GadgetInteger(min = 1, max = maxNKeyframes)
	int nStates = 3;
	

	
	//double smootherstep(double x) {
		// 6x^5 - 15x^4 + 10x^3
//		return x * x * x * (x * (x * 6 - 15) + 10);
	//}

	
	@Override
	public void init() {
		// Generišemo poligone na slučajan način unutar zadatih granica.
		
				
	}
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.hsb(0, 0, 0.2));
	
		if (showKeyframes) {
						
		}
		
		
		//t = smootherstep(t);
		
		
	}
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 600);
	}
}
