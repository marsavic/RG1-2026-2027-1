package topic8_bezier_curves;

import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetDouble;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetInteger;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.utils.Numeric;

import static xyz.marsavic.geometry.Vector.*;


public class Fish implements Drawing {
	
	@GadgetAnimation(start = true)
	double time = 0.0;
	
	@GadgetDouble(p = 0, q = 360)
	double hue = 20;                       // Boja ribe
	
	@GadgetDouble(p = 0.3, q = 1.5)
	double fat = 1.0;                      // Debljina ribe
	
	@GadgetDouble(p = 0, q = 40)
	double tailWag = 15;                   // Koliko se rep pomera
	
	@GadgetInteger(min = 0, max = 10)
	int nBubbles = 5;                      // Broj mehurića
	
	
	Vector nose = xy( 150, 0);             // Vrh njuške
	Vector tail = xy(-100, 0);             // Mesto gde telo prelazi u rep
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.hsb(200, 0.7, 0.5));
		
		// Pesak
		view.setFill(Color.hsb(45, 0.4, 0.9));
		view.fillBox(xy(-300, -300), xy(600, 70));
		
		Color bodyColor = Color.hsb(hue, 0.8, 0.95);
		Color finColor  = Color.hsb(hue, 0.9, 0.75);
		
		// Oba vrha repa se pomeraju po maloj kružnici (jedina animacija ribe).
		Vector wag = polar(tailWag, 0.5 * time);
		Vector tipTop    = xy(-200,  80).add(wag);
		Vector tipBottom = xy(-200, -80).add(wag);
		
		// Rep
		view.beginPath();
		view.moveTo(tail);
		view.curveCubicTo(xy(-130, 10), xy(-170, 60), tipTop);
		view.curveCubicTo(xy(-150, 20), xy(-150, -20), tipBottom);
		view.curveCubicTo(xy(-170, -60), xy(-130, -10), tail);
		view.setFill(finColor);
		view.fill();
		
		// Leđna peraja (crta se pre tela, pa telo prekriva njen donji deo)
		view.beginPath();
		view.moveTo(xy(70, 60 * fat));
		view.curveQuadraticTo(xy(30, 170 * fat), xy(-30, 70 * fat));
		view.setFill(finColor);
		view.fill();
		
		// Telo: gornja i donja kriva između njuške i repa
		view.beginPath();
		view.moveTo(nose);
		view.curveCubicTo(xy(90, 120 * fat), xy(-40, 100 * fat), tail);
		view.curveCubicTo(xy(-40, -100 * fat), xy(90, -120 * fat), nose);
		view.setFill(bodyColor);
		view.fill();
		
		// Oko
		view.setFill(Color.WHITE);
		view.fillCircleCentered(xy(95, 25 * fat), 12);
		view.setFill(Color.hsb(230, 0.5, 0.1));
		view.fillCircleCentered(xy(99, 25 * fat), 6);
		
		// Osmeh
		view.beginPath();
		view.moveTo(xy(135, -10));
		view.curveQuadraticTo(xy(120, -25), xy(105, -18));
		view.setLineCap(StrokeLineCap.ROUND);
		view.setLineWidth(4);
		view.setStroke(Color.hsb(10, 0.6, 0.3));
		view.stroke();
		
		// Mehurići se dižu od usta ka površini.
		view.setFill(Color.gray(1.0, 0.6));
		for (int i = 0; i < nBubbles; i++) {
			double t = Numeric.mod(0.3 * time + (double) i / nBubbles, 1.0);   // 0..1, put mehurića
			Vector c = xy(165 + 12 * (i % 3) + 20 * t, 15 + 220 * t);
			view.fillCircleCentered(c, 4 + 8 * t);
		}
	}
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(600, 600);
	}
	
}


