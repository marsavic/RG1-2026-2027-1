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
		
		
		// Rep
		
		
		// Leđna peraja (crta se pre tela, pa telo prekriva njen donji deo)
	
		
		// Telo: gornja i donja kriva između njuške i repa
		
		
		// Oko
		
		
		// Osmeh
		
		
		// Mehurići se dižu od usta ka površini.
		
		
		
	}
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(600, 600);
	}
	
}