package topic8_bezier_curves;

import java.util.SplittableRandom;

import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetBoolean;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetDouble;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetInteger;
import xyz.marsavic.geometry.Transformation;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.utils.Numeric;

import static xyz.marsavic.geometry.Vector.*;


public class Reindeer implements Drawing {
	
	@GadgetAnimation(start = true)
	double time = 0.0;
	
	@GadgetDouble(p = 0, q = 3)
	double speed = 0.8;                    // Brzina kasa (koraka u sekundi)
	
	@GadgetDouble(p = 0, q = 20)
	double bounce = 6;                     // Koliko telo poskakuje
	
	@GadgetDouble(p = 0, q = 20)
	double antlerSway = 5;                 // Koliko se rogovi njišu
	
	@GadgetDouble(p = 0, q = 150)
	double snowSpeed = 40;                 // Brzina padanja snega
	
	@GadgetInteger(min = 0, max = 300)
	int nSnow = 120;                       // Broj pahulja
	
	@GadgetBoolean
	boolean rudolph = true;                // Crveni nos koji svetli
	
	
	// Fiksne boje
	final Color coat  = Color.hsb(28, 0.65, 0.55);    // Boja dlake
	final Color scarf = Color.hsb(0, 0.85, 0.85);     // Boja šala
	
	
	static final int MAX_SNOW  = 300;
	static final int N_STARS   = 40;
	
	// Pahulje i zvezde se generišu jednom, da se ne bi menjale pri svakom crtanju.
	double[] snowX = new double[MAX_SNOW];
	double[] snowY = new double[MAX_SNOW];
	double[] snowR = new double[MAX_SNOW];
	double[] snowV = new double[MAX_SNOW];
	double[] starX = new double[N_STARS];
	double[] starY = new double[N_STARS];
	
	
	@Override
	public void init() {
		SplittableRandom rng = new SplittableRandom(12345);
		for (int i = 0; i < MAX_SNOW; i++) {
			snowX[i] = rng.nextDouble(-300, 300);
			snowY[i] = rng.nextDouble(0, 620);
			snowR[i] = rng.nextDouble(1.5, 3.5);
			snowV[i] = rng.nextDouble(0.5, 1.5);
		}
		for (int i = 0; i < N_STARS; i++) {
			starX[i] = rng.nextDouble(-300, 300);
			starY[i] = rng.nextDouble(0, 300);
		}
	}
	
	
	// Sinus i kosinus ugla zadatog u obrtajima (1 obrtaj = pun krug).
	double sinT(double turns) {
		return polar(1, turns).y();
	}
	
	double cosT(double turns) {
		return polar(1, turns).x();
	}
	
	
	// Tačka p koja se pomera po maloj kružnici (poluprečnika a, frekvencije f, faze phase).
	Vector wob(Vector p, double a, double f, double phase) {
		return xy(0,0);
	}
	
	
	// Noga: kvadratna Bezijeova kriva od kuka do stopala. Stopalo se njiše napred-nazad.
	// Faza phase je u obrtajima (0.5 = pola ciklusa).
	void leg(View view, Vector hip, double footX, double phase, Color c) {
		
	}
	
	
	// Rog sa dve grane. b je tačka na glavi gde rog počinje.
	void antler(View view, Vector b, Color c) {
		
	}
	
	
	void drawReindeer(View view) {
		view.setLineCap(StrokeLineCap.ROUND);
		
		Color dark = Color.hsb(25, 0.7, 0.35);
		
		// Udaljene noge (tamnije)
		
		
		// Rep
		
		
		// Telo
		
		
		// Svetliji stomak
		
		
		// Bliže noge
		
		
		// Vrat
		
		
		// Rogovi (zadnji tamniji, prednji svetliji)
		
		
		// Glava
		
		
		// Uvo (trese se)
		
		
		// Oko
		
		
		// Nos
		
		
		// Šal: oko vrata i kraj koji vijori
		
	}
	
	
	@Override
	public void draw(View view) {
		// Nebo
		DrawingUtils.clear(view, Color.hsb(230, 0.7, 0.16));
		
		// Zvezde koje trepere
		
		
		// Mesec
		
		
		// Snežno brdo (samo Bezijeove krive)
		
		
		// Irvas poskakuje celim telom
		
		
		// Sneg koji pada, ispred irvasa
		view.setFill(Color.gray(1.0, 0.9));
		
	}
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(600, 600);
	}
	
}