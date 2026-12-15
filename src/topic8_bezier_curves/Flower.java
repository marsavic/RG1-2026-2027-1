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
	
	// Koren cveta
	
	// levi list
	// leva ivica - kontrolna tačka 1
	// leva ivica - kontrolna tačka 2
	// vrh levog lista
	// desna ivica - kontrolna tačka 1
	// desna ivica - kontrolna tačka 2
	
	// stabljika
	// kontrolna tačka 1
	// kontrolna tačka 2

	// desni list
	// leva ivica - kontrolna tačka 1
	// leva ivica - kontrolna tačka 2
	// vrh levog lista
	// desna ivica - kontrolna tačka 1
	// desna ivica - kontrolna tačka 2
	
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
		
		

		// stabljika
		
		
		
		// desni list
		
		


		// latice
		
		for (int i = 0; i < nPetals; i++) {
		}		

		// centar cveta
		
		
	}
	
	
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(600, 600);
	}
	
}
