package topic6_procedural_generation;

import java.util.ArrayList;
import java.util.List;
import java.util.SplittableRandom;

import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetDouble;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetInteger;
import xyz.marsavic.geometry.Transformation;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.input.InputEvent;
import xyz.marsavic.input.InputState;
import xyz.marsavic.input.KeyCode;

import static xyz.marsavic.geometry.Vector.*;


public class Forest implements Drawing {
	
	@GadgetInteger(min = 1, max = 9)
	int nLevels = 6;                           // Broj nivoa grananja (poslednji nivo su listovi).
	
	@GadgetDouble(p = 0, q = 0.25)
	double angle = 0.08;                       // Ugao grananja u obrtajima.
	
	@GadgetDouble(p = 0.5, q = 0.9)
	double k = 0.72;                           // Koliko je svaka sledeća grana kraća od prethodne.
	
	@GadgetDouble(p = 0, q = 360)
	double leafHue = 110;                      // Osnovna nijansa lišća.
	
	
	static final double S_MIN = 10.0;          // Najmanja dužina debla.
	static final double S_MAX = 40.0;          // Najveća dužina debla.
	double gap = 6.0;                          // Minimalno rastojanje između krošnji.
	int maxFails = 2000;                       // Posle toliko uzastopnih neuspeha prestajemo da sadimo.
	
	SplittableRandom rng = new SplittableRandom();
	List<Tree> trees;
	
	
	// Stablo: pozicija podnožja, dužina debla s (krošnja ima poluprečnik oko 2s)
	// i pomeraj nijanse lišća.
	private static final class Tree {
		Vector pos;
		double s;
		double hueShift;
		
		Tree(Vector pos, double s, double hueShift) {
			this.pos = pos;
			this.s = s;
			this.hueShift = hueShift;
		}
	}
	
	
	// Najveća dužina debla za stablo u tački p, tako da krošnje (poluprečnika 2s) ostanu na razmaku gap.
	double getMaxSize(Vector p) {
		
		return 0;
	}
	
	
	void generateForest() {
		trees = new ArrayList<>();
		
		
		// Sortiramo od najdaljih (veće y) ka najbližim, da bliža stabla prekriju dalja.
		trees.sort((a, b) -> Double.compare(b.pos.y(), a.pos.y()));
	}
	
	
	@Override
	public void init() {
		generateForest();
	}
	
	
	// Grana dužine len, koja počinje u koordinatnom početku i raste naviše.
	void drawBranch(View view, Tree tree, int level, double len) {
		
		
		if (level == nLevels - 1) {
			// List na vrhu poslednje grane
			
			return;
		}
		
		for (int sign = -1; sign <= 1; sign += 2) {
			view.stateStore();
			
			// Grana se rotira oko svog podnožja, pa pomera na vrh roditelja.
			
			
			view.stateRestore();
		}
	}
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.hsb(200, 0.3, 0.95));
		
		// Tlo
		
		
		for (Tree tree : trees) {
			view.stateStore();
			
			view.stateRestore();
		}
	}
	
	
	@Override
	public void receiveEvent(View view, InputEvent event, InputState state, Vector pointerWorld, Vector pointerViewBase) {
		if (event.isKeyPress(KeyCode.ENTER)) {
			generateForest();
		}
	}
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 800);
	}
	
}