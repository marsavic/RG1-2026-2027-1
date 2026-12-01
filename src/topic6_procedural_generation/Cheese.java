package topic6_procedural_generation;

import java.util.ArrayList;
import java.util.List;
import xyz.marsavic.random.sampling.Sampler;

import javafx.scene.effect.InnerShadow;
import xyz.marsavic.input.KeyCode;
import javafx.scene.paint.Color;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.geometry.Box;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.input.InputEvent;
import xyz.marsavic.input.InputState;

import static xyz.marsavic.geometry.Vector.*;


public class Cheese implements Drawing {
	static final Sampler sampler = new Sampler();
	
	
	Box box = Box.cr(ZERO, xy(500, 500));
	
	double border = 4.0;
	double gap = 6.0;
	
	List<Hole> holes;
	
	
	@Override
	public void init() {
		generateHoles();
	}
	
	
	double getMaxRadius(Vector c) {
		
		return 0;
	}
	
	
	Vector getCenter() {
		return sampler.randomInBox(box);
	}
	
	
	void generateHoles() {
		holes = new ArrayList<>();
		
	}
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.hsb(50, 0.9, 0.9));
		
		
	}

	
	
	//@Override
	//public void receiveEvent(View view, InputEvent event, InputState state, Vector pointerWorld, Vector pointerViewBase) {
	//	if (event.isKeyPress(KeyCode.ENTER)) {
	//		generateHoles();
	//	}
	//}
	
	
	private static final class Hole {
		public static final double R_MIN = 8.0;
		public static final double R_MAX = 120.0;
		
		Vector c;
		double r;
		
		public Hole(Vector c, double r) {
			this.c = c;
			this.r = r;
		}	
	}	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 800);
	}	
}
