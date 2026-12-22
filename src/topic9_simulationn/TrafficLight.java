package topic9_simulationn;

import java.util.SplittableRandom;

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
import xyz.marsavic.input.KeyCode;

import static xyz.marsavic.geometry.Vector.*;


public class TrafficLight implements Drawing {
	
	@GadgetAnimation(start = true)
	double time = 0.0;
	
	double intervalTick = 1.0 / 300;     // Interval ažuriranja fizike
	
	
	// Fizika
	double kFriction  = -0.1;            // Koeficijent trenja (negativan, deluje suprotno od brzine)
	double gasForce   = 250.0;           // Sila gasa
	double brakeForce = 500.0;           // Sila kočenja
	
	// Scena
	double stopLine       = 0;           // x koordinata linije ispred semafora
	double carHalf        = 40;          // Polovina dužine automobila
	double startSpeed     = 250;         // Brzina kojom kola ulaze sa leve ivice
	double followDistance = 130;         // Rastojanje koje auto iza pokušava da drži
	double reactionLimit  = 1.0;         // Posle koliko sekundi od zelenog počinje ablendovanje
	double policeDuration = 4.0;         // Koliko sekundi traje policijsko svetlo
	
	
	
	double t = 0.0;                      // Trenutak u kome je poslednji put ažurirano
	double tAppear;                      // Kad se pojave kola
	double tGreen;                       // Kad se upali zeleno
	double tFailed;                      // Kad smo prošli na crveno
	
	boolean brake = false;               // Levi klik
	boolean gas = false;                 // Desni klik
	
	boolean started;                     // Da li je igrač dao gas posle zelenog
	double reaction;                     // Vreme reakcije u sekundama
	
	SplittableRandom rng = new SplittableRandom();
	
	
	

	
	void restart() {
		
	}
	
	
	
	
	@Override
	public void draw(View view) {
		
	}
	
	
	@Override
	public void receiveEvent(View view, InputEvent event, InputState state, Vector pointerWorld, Vector pointerViewBase) {
		brake = state.mouseButtonPressed(1);      // Levi klik
		gas   = state.mouseButtonPressed(3);      // Desni klik
		
		if (event.isKeyPress(KeyCode.ENTER)) {
			restart();
		}
	}
	
	
	public static void main(String[] args) {
		DrawingApplication.launch(800, 800);
	}
	
}