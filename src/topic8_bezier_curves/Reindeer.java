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
		return p.add(polar(a, f * time + phase));
	}
	
	
	// Noga: kvadratna Bezijeova kriva od kuka do stopala. Stopalo se njiše napred-nazad.
	// Faza phase je u obrtajima (0.5 = pola ciklusa).
	void leg(View view, Vector hip, double footX, double phase, Color c) {
		double a = speed * time + phase;
		Vector foot = xy(footX + 22 * sinT(a), -190 + 6 * Math.max(0, cosT(a)));
		
		view.beginPath();
		view.moveTo(hip);
		view.curveQuadraticTo(hip.add(xy(25, -50)), foot);
		view.setLineWidth(22);
		view.setStroke(c);
		view.stroke();
		
		view.setFill(Color.hsb(25, 0.5, 0.15));
		view.fillCircleCentered(foot, 12);
	}
	
	
	// Rog sa dve grane. b je tačka na glavi gde rog počinje.
	void antler(View view, Vector b, Color c) {
		view.setStroke(c);
		
		view.beginPath();
		view.moveTo(b);
		view.curveCubicTo(b.add(xy(-35, 30)), b.add(xy(-10, 65)), wob(b.add(xy(-15, 95)), antlerSway, 0.5, 0.0));
		view.setLineWidth(9);
		view.stroke();
		
		view.beginPath();
		view.moveTo(b.add(xy(-14, 38)));
		view.curveQuadraticTo(b.add(xy(8, 50)), wob(b.add(xy(25, 80)), 0.8 * antlerSway, 0.5, 0.2));
		view.setLineWidth(7);
		view.stroke();
		
		view.beginPath();
		view.moveTo(b.add(xy(-16, 65)));
		view.curveQuadraticTo(b.add(xy(-38, 78)), wob(b.add(xy(-55, 105)), 0.8 * antlerSway, 0.5, 0.4));
		view.setLineWidth(6);
		view.stroke();
	}
	
	
	void drawReindeer(View view) {
		view.setLineCap(StrokeLineCap.ROUND);
		
		Color dark = Color.hsb(25, 0.7, 0.35);
		
		// Udaljene noge (tamnije)
		leg(view, xy(-100, -90), -125, 0.5, dark);
		leg(view, xy(  75, -90),  100, 0.0, dark);
		
		// Rep
		view.beginPath();
		view.moveTo(xy(-170, -35));
		view.curveCubicTo(wob(xy(-195, -30), 6, 1.0, 0), xy(-205, -5), wob(xy(-195, 15), 10, 0.6, 0));
		view.setLineWidth(14);
		view.setStroke(Color.hsb(35, 0.2, 0.95));
		view.stroke();
		
		// Telo
		view.beginPath();
		view.moveTo(xy(-150, -20));
		view.curveCubicTo(xy(-120, 50),   xy(40, 60),     xy(90, 10));       // leđa
		view.curveCubicTo(xy(130, -20),   xy(130, -80),   xy(80, -110));     // grudi
		view.curveCubicTo(xy(20, -140),   xy(-100, -140), xy(-150, -90));    // stomak
		view.curveCubicTo(xy(-185, -60),  xy(-185, -30),  xy(-150, -20));    // zadnjica
		view.setFill(coat);
		view.fill();
		
		// Svetliji stomak
		view.beginPath();
		view.moveTo(xy(-110, -95));
		view.curveCubicTo(xy(-60, -125), xy(20, -125), xy(70, -100));
		view.curveCubicTo(xy(30, -105),  xy(-40, -105), xy(-110, -95));
		view.setFill(Color.hsb(33, 0.35, 0.75));
		view.fill();
		
		// Bliže noge
		leg(view, xy(-110, -90), -130, 0.0, coat);
		leg(view, xy(  60, -90),   95, 0.5, coat);
		
		// Vrat
		view.beginPath();
		view.moveTo(xy(40, 15));
		view.curveCubicTo(xy(65, 60),  xy(80, 100), xy(100, 130));
		view.curveCubicTo(xy(125, 105), xy(135, 70), xy(135, 35));
		view.curveCubicTo(xy(130, 5),   xy(90, -25), xy(40, 15));
		view.setFill(coat);
		view.fill();
		
		// Rogovi (zadnji tamniji, prednji svetliji)
		antler(view, xy(115, 150), Color.hsb(40, 0.25, 0.75));
		antler(view, xy(135, 152), Color.hsb(40, 0.20, 0.95));
		
		// Glava
		view.beginPath();
		view.moveTo(xy(105, 70));
		view.curveCubicTo(xy(95, 110),  xy(100, 150), xy(135, 158));   // čelo
		view.curveCubicTo(xy(165, 165), xy(195, 125), xy(205, 105));   // gornji deo njuške
		view.curveCubicTo(xy(212, 90),  xy(195, 78),  xy(180, 80));    // vrh njuške
		view.curveCubicTo(xy(155, 82),  xy(140, 60),  xy(125, 55));    // vilica
		view.curveCubicTo(xy(115, 52),  xy(108, 60),  xy(105, 70));
		view.setFill(coat);
		view.fill();
		
		// Uvo (trese se)
		view.beginPath();
		view.moveTo(xy(112, 148));
		view.curveCubicTo(wob(xy(85, 165), 5, 0.9, 0), wob(xy(70, 140), 5, 0.9, 0), wob(xy(88, 125), 4, 0.9, 0));
		view.curveCubicTo(xy(95, 135), xy(105, 138), xy(112, 148));
		view.setFill(dark);
		view.fill();
		
		// Oko
		view.setFill(Color.WHITE);
		view.fillCircleCentered(xy(152, 130), 7);
		view.setFill(Color.hsb(230, 0.5, 0.1));
		view.fillCircleCentered(xy(155, 129), 3.5);
		
		// Nos
		if (rudolph) {
			double g = 0.5 + 0.5 * sinT(0.5 * time);      // 0..1, svetlucanje
			view.setFill(Color.hsb(0, 0.9, 1.0, 0.15 + 0.3 * g));
			view.fillCircleCentered(xy(207, 100), 18 + 10 * g);
			view.setFill(Color.hsb(0, 0.9, 0.95));
		} else {
			view.setFill(Color.hsb(20, 0.5, 0.2));
		}
		view.fillCircleCentered(xy(207, 100), 11);
		
		// Šal: oko vrata i kraj koji vijori
		view.beginPath();
		view.moveTo(xy(55, 15));
		view.curveQuadraticTo(xy(95, 40), xy(130, 40));
		view.setLineWidth(22);
		view.setStroke(scarf);
		view.stroke();
		
		view.beginPath();
		view.moveTo(xy(65, 20));
		view.curveCubicTo(wob(xy(30, 5), 6, 0.7, 0), wob(xy(10, 40), 8, 0.7, 0.3), wob(xy(-30, 10), 8, 0.7, 0.5));
		view.setLineWidth(16);
		view.setStroke(scarf);
		view.stroke();
	}
	
	
	@Override
	public void draw(View view) {
		// Nebo
		DrawingUtils.clear(view, Color.hsb(230, 0.7, 0.16));
		
		// Zvezde koje trepere
		for (int i = 0; i < N_STARS; i++) {
			double b = 0.6 + 0.4 * sinT(0.3 * time + 0.17 * i);
			view.setFill(Color.gray(b));
			view.fillCircleCentered(xy(starX[i], starY[i]), 1.5);
		}
		
		// Mesec
		view.setFill(Color.hsb(50, 0.15, 1.0));
		view.fillCircleCentered(xy(-200, 225), 38);
		
		// Snežno brdo (samo Bezijeove krive)
		view.beginPath();
		view.moveTo(xy(-300, -170));
		view.curveCubicTo(xy(-150, -130), xy(0, -230),    xy(150, -175));
		view.curveCubicTo(xy(220, -155),  xy(260, -175),  xy(300, -185));
		view.curveCubicTo(xy(300, -250),  xy(300, -280),  xy(300, -300));
		view.curveCubicTo(xy(100, -300),  xy(-100, -300), xy(-300, -300));
		view.curveCubicTo(xy(-300, -250), xy(-300, -200), xy(-300, -170));
		view.setFill(Color.hsb(210, 0.08, 0.97));
		view.fill();
		
		// Irvas poskakuje celim telom
		double bob = bounce * Math.abs(sinT(speed * time));
		view.stateStore();
		view.addTransformation(Transformation.translation(xy(0, bob)));
		drawReindeer(view);
		view.stateRestore();
		
		// Sneg koji pada, ispred irvasa
		view.setFill(Color.gray(1.0, 0.9));
		for (int i = 0; i < nSnow; i++) {
			double x = snowX[i] + 10 * sinT(0.16 * time + 0.13 * i);
			double y = Numeric.mod(snowY[i] - snowSpeed * time * snowV[i], 620) - 310;
			view.fillCircleCentered(xy(x, y), snowR[i]);
		}
	}
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(600, 600);
	}
	
}
