package topic9_simulationn;

import javafx.scene.paint.Color;
import xyz.marsavic.drawingfx.application.DrawingApplication;
import xyz.marsavic.drawingfx.drawing.Drawing;
import xyz.marsavic.drawingfx.drawing.DrawingUtils;
import xyz.marsavic.drawingfx.drawing.View;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetAnimation;
import xyz.marsavic.geometry.Transformation;
import xyz.marsavic.geometry.Vector;
import xyz.marsavic.input.InputEvent;
import xyz.marsavic.input.InputState;

import static xyz.marsavic.geometry.Vector.*;



public class Drive implements Drawing {
	
	@GadgetAnimation(start = true)
	double time = 0.0;
	
	double intervalTick = 1.0 / 300;  // Interval ažuriranja fizike
	
	
	
	double kFriction = -1.0;          // Koeficijent trenja (negativan, jer deluje u pravcu suprotnom od brzine)

	double t = 0.0;                   // Trenutak u kome je poslednji put ažurirano
	Vector p = ZERO;                  // Položaj u tom trenutku
	Vector v = ZERO;                  // Brzina u tom trenutku
	
	
	Vector fDrive;                    // Sila koja potiče od "gasa"
	boolean drive = false;            // Da li pritiskamo gas
	Vector pointer = ZERO;            // Tačka ka kojoj deluje ta sila
	double forceIntensity = 800.0;    // Intenzitet sile koja deluje na kola kad je pritisnut gas
	
	
	
	void update() {
		fDrive = drive ? pointer.sub(p).normalizedTo(forceIntensity) : ZERO;

		 // Stavljamo da je trenje proporcionalno brzini (iako to baš nije)
		 Vector fFriction = v.mul(kFriction);
		 // Ubrzanje je zbir svih sila podeljen sa masom a = F/m (smatramo da je masa 1)
		 Vector a = fDrive.add(fFriction);
		 // p = p + v*dt + 0.5*a*dt^2
		 p = p.add(v.mul(intervalTick)).add(a.mul(intervalTick*intervalTick/2));
		 // v = v + a*dt
		 v = v.add(a.mul(intervalTick));
		 // t = t + dt
		 t += intervalTick;
	}
	
	
	void updateTo(double time) {
		while (t + intervalTick <= time) {
			update();
		}
	}
	
	
	void drawCar(View view) {
		view.stateStore();
		
		view.addTransformation(Transformation.identity()
				.rotate(v.angle())
				.translate(p)
				);
		
		view.setFill(Color.hsb(0, 0.0, 0.25));
		view.fillBox(xy(-30, -30), xy(20, 60));
		view.fillBox(xy( 10, -30), xy(20, 60));
		
		view.setFill(Color.hsb(0, 0.7, 0.8));
		view.fillBox(xy(-40, -20), xy(80, 40));
		
		view.stateRestore();
	}
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.gray(0.125));
		
		updateTo(time);
		
		drawCar(view);
	}
	
	
	@Override
	public void receiveEvent(View view, InputEvent event, InputState state, Vector pointerWorld, Vector pointerViewBase) {
		drive = state.mouseButtonPressed(1); // Levi klik 1, a desni klik 3
		pointer = pointerWorld;
	}	
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 800);
	}
	
}
