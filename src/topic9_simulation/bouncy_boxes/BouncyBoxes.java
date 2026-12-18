package topic9_simulation.bouncy_boxes;

import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetBoolean;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.random.sampling.Sampler;

import static xyz.marsavic.geometry.Vector.*;

enum Type {Formula, Events, Ticks}

public class BouncyBoxes implements Drawing {
	static final Sampler sampler = new Sampler(0x425DCB244432568EL);
	

	final Vector areaP = xy(-300, -200);
	final Vector areaD = xy( 600,  400);
	
	int nBoxes = 16;
	Box[] boxes;

	Vector r = xy(10);
	
	
	@GadgetAnimation
	double time = 0.0;

	@GadgetBoolean
	boolean showVelocities = false;

	Type type = Type.Events;
	
	
	{
		boxes = new Box[nBoxes];
		for (int i = 0; i < nBoxes; i++) {
			Vector p = sampler.randomInBox(areaD);
			Vector v = sampler.randomGaussian(100);
			Color color = Color.hsb(360.0 * i / nBoxes, 0.7, 0.9);
			
			boxes[i] = switch (type) {
				case Formula -> new Box_Formula(areaD, p, v, color);
				case Events  -> new Box_Events (areaD, p, v, color);
				case Ticks   -> new Box_Ticks  (areaD, p, v, color);
			};
		}
	}
	

	Font font = new Font(24);
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.hsb(0, 0, 0.125));
		
		view.setFill(Color.hsb(0, 0, 0, 0.3));
		view.fillBox(areaP.sub(r), areaD.add(r.mul(2)));		

		view.setStroke(Color.WHITE);
		for (Box box : boxes) {			
			Vector p = areaP.add(box.getPosition(time));
			Vector v = box.getVelocity(time);

			view.setFill(box.getColor());
			view.fillBoxCentered(p, r);
			
			if (showVelocities) {
				DrawingUtils.drawArrow(view, p, v.mul(0.3));
			}
		}
		
		view.setFont(font);
		view.setFill(Color.WHITE);
		view.fillTextNativeOrientation(type.name(), areaP.sub(xy(0, 50)));
	}
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 600);
	}

}
