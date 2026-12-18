package topic9_simulation.demo;

import javafx.scene.paint.Color;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.application.Options;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.*;
import xyz.marsavic.drawingfx.utils.camera.CameraSimple;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.input.InputEvent;
import xyz.marsavic.input.InputState;
import xyz.marsavic.input.KeyCode;
import xyz.marsavic.random.fixed.continuous.FractalNoise1D;
import xyz.marsavic.utils.Numeric;

import java.util.Arrays;
import java.util.SplittableRandom;
import java.util.function.UnaryOperator;

import static xyz.marsavic.geometry.Vector.*;


class Unit2 {
	int type;
	Vector p, v, f;
	
	
	public Unit2(int type, Vector p, Vector v) {
		this.type = type;
		this.p = p;
		this.v = v;
	}
}


public class SmoothLife2 implements Drawing {
	@GadgetAnimation(start = false, speed = 1)
	double time;

//	@GadgetDoubleLogarithmic(p = 1e-6, q = 1)
	double timeTickInterval = 1.0/75;

	
	@GadgetLongRandomStream(seed = 1360985409318l)
	Long seed = 0l;
	Long seedLast = null;
	
	@GadgetDouble(p = 0, q = 6)
	double friction = 3;
	
	
	static final double size = 700;
	double sizeFactor = 2.0;

	@GadgetDouble(p = 10, q = size/2)
	double forceRadius = 175;
	
	@GadgetDoubleLogarithmic(p = 0.1, q = 10)
	double forceRuggedness = 2;

	Vector boxD = xy(size);
	Vector boxP = boxD.div(-2);
	

	double massMin = 1;
	double massMax = 3;
	
	
	@GadgetInteger(min = 1, max = 6)
	int nTypes = 2;
	int nTypesLast = 0;
	
	double[] mass;
	double[] radius;
	UnaryOperator<Vector>[][] interactions;

	int nUnits = 200;
	Unit2[] units;
	

	SplittableRandom rng;

	
	CameraSimple camera = new CameraSimple();
	Unit2 unitFollow = null;
	Vector offset = ZERO;

	double timeTickNext;

	
	@Override
	public void init() {
		time = 0.0;
		timeTickNext = time + timeTickInterval;
		rng = new SplittableRandom(seed);
		initTypes();
		initUnits();
	}

	
	@SuppressWarnings("unchecked")
	void initTypes() {
		mass = new double[nTypes];
		radius = new double[nTypes];
		for (int it = 0; it < nTypes; it++) {
			mass[it] = massMin * Math.pow(massMax / massMin, rng.nextDouble());
			radius[it] = Math.sqrt(mass[it]);
		}
		
		interactions = new UnaryOperator[nTypes][nTypes];
		
		for (int itA_ = 0; itA_ < nTypes; itA_++) {
			for (int itB_ = 0; itB_ < nTypes; itB_++) {
				final int itA = itA_;
				final int itB = itB_;
		
				final FractalNoise1D fnP = new FractalNoise1D(3, Numeric.PHI, Numeric.PHI, rng.nextLong());
				final FractalNoise1D fnN = new FractalNoise1D(3, Numeric.PHI, Numeric.PHI, rng.nextLong());
				
				interactions[itA][itB] = (Vector r) -> {
					double d = r.length();
					Vector rn = r.normalized();
					Vector f = ZERO;
					
					double s = d - sizeFactor * (radius[itA] + radius[itB]); 
					if (s < 0) {
						f = f.add(rn.mul(300*s));
					}
					if (d < forceRadius) {
						double x = d / forceRadius;
						double cp = fnP.getGaussian(x*forceRuggedness);
						double cn = fnN.getGaussian(x*forceRuggedness);

						Vector c = rn.mul(cp).add(rn.perp().mul(cn));
						f = f.add(c.mul(10 * mass[itB] * (1 - x*x*x*x)));
					}
					
					return f;
				};
			}
		}
	}
	
	
	void initUnits() {
		units = new Unit2[nUnits];
		for (int iu = 0; iu < nUnits; iu++) {
			units[iu] = new Unit2(
					rng.nextInt(nTypes),
					xy(rng.nextDouble(), rng.nextDouble()).mul(boxD),
					ZERO
			);
		}
	}


	Vector force(Unit2 a) {
		Vector f = ZERO;
		for (Unit2 b : units) {
			if (a != b) {
				Vector d = f((x, m) -> (x < m-x ? -x < x+m ? x : x+m : -(m-x)), b.p.sub(a.p).mod(boxD), boxD);
				f = f.add(interactions[a.type][b.type].apply(d));
			}
		}
		return f;
	}
	
	
	void update() {
		Arrays.stream(units).parallel().forEach(unit -> {
			unit.f = force(unit);
		});

		Arrays.stream(units).parallel().forEach(unit -> {
			Vector a = unit.f.div(mass[unit.type]);
			double speed = unit.v.length();
			if (speed > 0) {
				a = a.sub(unit.v.normalizedTo(friction*speed));
			}
			unit.v = unit.v.add(a.mul(timeTickInterval));
			unit.p = unit.p.add(unit.v.mul(timeTickInterval)).add(a.mul(timeTickInterval*timeTickInterval/2)).mod(boxD);
		});

		timeTickNext += timeTickInterval;
	}

	
	Vector getDisplayPosition(Vector v) {
		return v.mod(boxP.add(offset), boxD);	
	}
	

	@Override
	public void draw(View view) {
		if (seed != seedLast || nTypes != nTypesLast) {
			init();
			seedLast = seed;
			nTypesLast = nTypes;

		}
		
		while (timeTickNext <= time) {
			update();
		}

		
		view.addTransformation(camera.getTransformation());
		if (unitFollow != null) {
			camera.setWorldFocusPoint(getDisplayPosition(unitFollow.p));
		}
		offset = camera.getWorldFocusPoint();

		
		DrawingUtils.clear(view, Color.gray(0.0));
		view.setLineWidth(1.0);
		view.setStroke(Color.gray(1, 0.2));
		view.strokeBox(boxP.add(offset), boxD);
		
		for (Unit2 unit : units) {
			view.setFill(Color.hsb(360.0 * Numeric.PHI * unit.type, 0.6, 1.0));
			view.fillCircleCentered(getDisplayPosition(unit.p), sizeFactor * radius[unit.type]);
		}
	}

	
	@Override
	public void receiveEvent(View view, InputEvent event, InputState state, Vector pointerWorld, Vector pointerViewBase) {
		if (event.isKeyPress(KeyCode.A)) {
			double dBest = Double.POSITIVE_INFINITY;
			for (Unit2 unit : units) {
				double d = pointerWorld.distanceTo(getDisplayPosition(unit.p));
				if (d < dBest) {
					dBest = d;
					unitFollow = unit;
				}
			}
		}
		
		if (event.isKeyPress(KeyCode.SEMICOLON)) {
			unitFollow = null;
		}
		
		camera.receiveEvent(view, event, state, pointerWorld, pointerViewBase);
	}	

	
	public static void main(String[] args) {
		Options options = new Options();
		options.drawingSize = xy(SmoothLife2.size + 100);
		
		DrawingApplication.launch(options);
	}
}
