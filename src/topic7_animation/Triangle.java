package topic7_animation;

import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineJoin;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetDouble;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetVector;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.utils.Numeric;

import static xyz.marsavic.geometry.Vector.*;


public class Triangle implements Drawing {
	
	@GadgetAnimation
	double time = 0.0;

	@GadgetVector
	Vector p0 = xy(-200, -200);

	@GadgetVector
	Vector p1 = xy(300, -100);
	
	@GadgetVector
	Vector p2 = xy(100, 200);
	
	@GadgetDouble(p = 0, q = 1000)
	double speed = 300;                                 // Brzina kretanja loptice (u pikselima po sekundi).
	
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.gray(0.125));
		
		view.setLineJoin(StrokeLineJoin.ROUND);         // Spojevi linija su zaobljeni.
		view.setStroke(Color.DODGERBLUE);
		view.setLineWidth(4);
		view.strokePolygon(p0, p1, p2);
		
		double l0 = p0.distanceTo(p1);                  // Dužina stranice 0
		double l1 = p1.distanceTo(p2);                  // Dužina stranice 1
		double l2 = p2.distanceTo(p0);                  // Dužina stranice 2
		double l = l0 + l1 + l2;                        // Obim trougla
		
		// Vremena normalizujemo tako da je vreme obilaženja trougla jednako 1.0.
		
		double dt0 = l0 / l;                            // Normalizovano trajanje boravka na stranici 0
		double dt1 = l1 / l;                            // Normalizovano trajanje boravka na stranici 1
		double dt2 = l2 / l;                            // Normalizovano trajanje boravka na stranici 2
		                                                // Ukupno je dt0 + dt1 + dt2 = 1, što je normalizovano vreme obilaska trougla.
		
		double t0 = 0;                                  // Momenat prolaska kroz teme 0
		double t1 = t0 + dt0;                           // Momenat prolaska kroz teme 1
		double t2 = t1 + dt1;                           // Momenat prolaska kroz teme 2
		
		// Računamo parametar t iz [0, 1), koji nam govori gde smo u trouglu. Kada je 0 onda smo u tački p0.
		// time * speed                     = ukupno pređena razdaljina
		// time * speed / l                 = koliko puta smo obišli trougao (npr. 3.46 puta)
		// Numeric.mod(time * speed / l, 1) = gde smo trenutno u trouglu (npr. Numeric.mod(3.46, 1) = 0.46)
		// Numeric.mod(x, m) je kao x % m samo što uvek vraća broj iz [0, m), tj. "lepo" radi i za negativne vrednosti.
		
		double t = Numeric.mod(time * speed / l, 1); 
		
		Vector q0, q1;    // Početna i krajnja tačka stranice na kojoj se nalazimo
		double k;         // Parametar interpolacije za trenutnu stranicu iz [0, 1). 0 - na početnoj tački smo, 1 - na krajnjoj tački smo
		
		if (t < t1) { q0 = p0; q1 = p1; k = (t - t0) / dt0; } else   // Ako smo na stranici 0
		if (t < t2) { q0 = p1; q1 = p2; k = (t - t1) / dt1; } else   // Ako smo na stranici 1
		            { q0 = p2; q1 = p0; k = (t - t2) / dt2; }        // Ako smo na stranici 2
		
		Vector p = lerp(q0, q1, k); // Računamo poziciju interpolacijom između početne i krajnje tačke.
		
		view.setFill(Color.ORANGERED);
		view.fillCircleCentered(p, 16);
	}
	
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 800);
	}
	
}
