package topic9_simulation.demo;

import javafx.scene.effect.GaussianBlur;
import javafx.scene.paint.Color;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetBoolean;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetDoubleLogarithmic;
import xyz.marsavic.drawingfx.utils.camera.CameraSimple;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.input.InputEvent;
import xyz.marsavic.input.InputState;
import xyz.marsavic.input.KeyCode;
import xyz.marsavic.random.sampling.Sampler;

import java.util.Arrays;
import java.util.Objects;
import java.util.stream.IntStream;

import static xyz.marsavic.geometry.Vector.*;


class Star {
	Vector p, v, a;
	double m;
	double r;


	public Star(Vector p, Vector v, double m) {
		this.p = p;
		this.v = v;
		this.m = m;
		a = ZERO;
		r = Math.pow(Math.abs(m), 1.0/3);
	}
}


public class Gravity implements Drawing {
	@GadgetAnimation
	Double time = 0.0;

	@GadgetBoolean
	Boolean clear = true;

	@GadgetBoolean
	Boolean showVelocity = false;

	@GadgetBoolean
	Boolean showAcceleration = false;

	@GadgetDoubleLogarithmic(p = 1e-6, q = 1)
	Double timeTickInterval = 0.005;

	@GadgetDoubleLogarithmic(p = 0.01, q = 100000)
	Double gamma = 100.0;

	@GadgetDoubleLogarithmic(p = 1, q = 1000000)
	Double mag = 1.0;

	CameraSimple camera = new CameraSimple();

	double timeTickNext = 0.0 + timeTickInterval;

	double pStD = 100.0;
	double vStD = 10.0;
	double massMin = 1;
	double massMax = 2;
	double minJoinDist = 1;


	Sampler sampler;

	int nStars = 1000;     // Početni broj zvezda.
	Star[] stars;

	Star center = null;    // Zvezda koju kamera prati.



	@Override
	public void init() {
		sampler = new Sampler();

		stars = new Star[nStars];
		for (int i = 0; i < nStars; i++) {
			Vector p = sampler.randomGaussian(pStD);
			Vector v = sampler.randomGaussian(vStD);
			stars[i] = new Star(
					p,
					v,
					massMin * Math.pow(massMax/massMin, sampler.uniform())
//					random.nextDouble() < 0.5 ? -1 * random.nextDouble() : 9 * random.nextDouble()
			);
		}

		Vector imp = ZERO;
		double m = 0;
		for (Star s : stars) {
			imp = imp.add(s.v.mul(s.m));
			m += s.m;
		}
		imp = imp.div(m);

		for (Star s : stars) {
			s.v = s.v.sub(imp);
		}
	}


	void tick() {
		// Položaje na početku otkucaja čuvamo u posebnom nizu, jer zvezde menjamo paralelno.
		int n = stars.length;
		Vector[] p = new Vector[n];
		for (int i = 0; i < n; i++) {
			p[i] = stars[i].p;
		}

		double g = gamma;
		double dt = timeTickInterval;
		int[] partner = new int[n];    // Zvezda j > i sa kojom se zvezda i sudarila, ili -1.

		IntStream.range(0, n).parallel().forEach(i -> {
			Vector a = ZERO;
			partner[i] = -1;
			for (int j = 0; j < n; j++) {
				if (j != i) {
					Vector d = p[j].sub(p[i]);
					double l = d.length();
					a = a.add(d.mul(g * stars[j].m / (l * l * l)));

					if (j > i && l < 0.4 * (stars[i].r + stars[j].r)) {
						partner[i] = j;
					}
				}
			}

			Star s = stars[i];
			s.a = a;
			// Poluimplicitni Ojlerov korak: prvo brzina, pa položaj sa novom brzinom.
			s.v = s.v.add(a.mul(dt));
			s.p = s.p.add(s.v.mul(dt));
		});

		// Spajanje zvezda koje su se sudarile (sekvencijalno, jer menja niz stars).
		// Ako se zvezda sudarila sa više zvezda, ostala spajanja se dešavaju u narednim otkucajima.
		boolean merged = false;
		for (int i = 0; i < n; i++) {
			int j = partner[i];
			if (j >= 0 && stars[i] != null && stars[j] != null) {
				Star si = stars[i];
				Star sj = stars[j];
				stars[i] = new Star(
						si.p.mul(si.m).add(sj.p.mul(sj.m)).div(si.m + sj.m),
						si.v.mul(si.m).add(sj.v.mul(sj.m)).div(si.m + sj.m),
						si.m + sj.m
				);
				stars[j] = null;
				if (center == si || center == sj) {
					center = stars[i];
				}
				merged = true;
			}
		}
		if (merged) {
			stars = Arrays.stream(stars).filter(Objects::nonNull).toArray(Star[]::new);
		}
	}


	@Override
	public void draw(View view) {
		while (timeTickNext <= time) {
			tick();
			timeTickNext += timeTickInterval;
		}


		view.addTransformation(camera.getTransformation());

		// Zamućenje celog frejma jednom (applyEffect) je mnogo brže od zamućenja svake zvezde posebno
		// (setEffect). Kod tragova (clear isključen) bi ponovljeno zamućenje celog frejma razmazalo
		// tragove, pa tada zamućujemo svaku zvezdu posebno.
		GaussianBlur blur = new GaussianBlur(2);
		view.setEffect(clear ? null : blur);
		if (clear) {
			DrawingUtils.clear(view, Color.hsb(0, 0, 0));
//			DrawingUtils.drawGrid(view, 100, 4, Color.hsb(0, 0, 0.1));
		}


		if (center != null) {
			camera.setWorldFocusPoint(center.p);
		}

		// Iscrtavanje.

		view.setLineWidth(mag);

		for (Star s : stars) {
			if (showAcceleration) {
				view.setStroke(Color.hsb(210, 0.6, 0.8));
				DrawingUtils.drawArrow(view, s.p, s.a.mul(mag));
			}
			if (showVelocity) {
				view.setStroke(Color.hsb(330, 0.6, 0.8));
				DrawingUtils.drawArrow(view, s.p, s.v.mul(mag));
			}
			double k = Math.tanh(0.1 * s.r);
			view.setFill(Color.hsb(s.m > 0 ? 30 : 210, 0.6 * (1-k), 0.8 + 0.2*k, 1.0));
			view.fillCircleCentered(s.p, s.r * mag);
		}

		if (clear) {
			view.applyEffect(blur);
		}

//		DrawingUtils.drawInfoText(view, "Stars: " + stars.length);
	}


	@Override
	public void receiveEvent(View view, InputEvent event, InputState state, Vector pointerWorld, Vector pointerViewBase) {
		if (event.isKeyPress(KeyCode.A)) {
			double dBest = Double.POSITIVE_INFINITY;
			for (Star s : stars) {
				double d = pointerWorld.distanceTo(s.p);
				if (d < dBest) {
					dBest = d;
					center = s;
				}
			}
		}

		if (event.isKeyPress(KeyCode.SEMICOLON)) {
			center = null;
		}

		camera.receiveEvent(view, event, state, pointerWorld, pointerViewBase);
	}


	public static void main(String[] args) {
		DrawingApplication.launch(600, 600);
	}
}
