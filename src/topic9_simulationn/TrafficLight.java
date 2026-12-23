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
	
	
	// Jedan automobil na putu (put je prava, pa nam trebaju samo položaj i brzina po x-osi).
	private static final class Car {
		double x, v;
		boolean brakeLights = false;
		
		Car(double x, double v) {
			this.x = x;
			this.v = v;
		}
	}
	
	enum Phase { WAIT, RED, GREEN, DONE, FAILED }
	
	
	Phase phase;
	Car player;                          // Auto koji kontrolišemo
	Car other;                           // Auto iza nas
	
	double t = 0.0;                      // Trenutak u kome je poslednji put ažurirano
	double tAppear;                      // Kad se pojave kola
	double tGreen;                       // Kad se upali zeleno
	double tFailed;                      // Kad smo prošli na crveno
	
	boolean brake = false;               // Levi klik
	boolean gas = false;                 // Desni klik
	
	boolean started;                     // Da li je igrač dao gas posle zelenog
	double reaction;                     // Vreme reakcije u sekundama
	
	SplittableRandom rng = new SplittableRandom();
	
	
	
	@Override
	public void init() {
		restart();
	}
	
	
	void restart() {
		phase = Phase.WAIT;
		player = null;
		other = null;
		tAppear = t + rng.nextDouble(1, 5);     // Kola se pojave za 1 do 5 sekundi
		started = false;
		reaction = 0;
	}
	
	
	// Jedan korak fizike za jedan automobil. fDrive je sila (negativna znači kočenje).
	void step(Car car, double fDrive) {
		double a = fDrive + car.v * kFriction;      // Masa je 1, pa je ubrzanje jednako sili
		double vNew = car.v + a * intervalTick;
		
		if (vNew < 0) {
			// Auto se zaustavlja u toku ovog koraka (ne sme da krene unazad).
			car.x += car.v * car.v / (2 * -a);
			car.v = 0;
		} else {
			car.x += car.v * intervalTick + a * intervalTick * intervalTick / 2;
			car.v = vNew;
		}
	}
	
	
	void update() {
		if (phase == Phase.WAIT) {
			if (t >= tAppear) {
				// Kola se pojave tik iza leve ivice ekrana (ekran je od -400 do 400) i uđu u kadar.
				player = new Car(-445, startSpeed);
				other  = new Car(-575, startSpeed);
				tGreen = t + rng.nextDouble(3, 8);     // Zeleno se pali za 3 do 8 sekundi
				phase = Phase.RED;
			}
		} else {
			// Igrač: kočnica ima prednost nad gasom.
			double fPlayer = 0;
			if (brake) {
				fPlayer = -brakeForce;
			} else if (gas) {
				fPlayer = gasForce;
			}
			player.brakeLights = brake;
			step(player, fPlayer);
			
			// Auto iza: pokušava da bude followDistance iza igrača i da ima njegovu brzinu.
			double target = player.x - followDistance;
			double fOther = 8 * (target - other.x) + 6 * (player.v - other.v);
			fOther = Math.max(-1.5 * brakeForce, Math.min(gasForce, fOther));
			other.brakeLights = fOther < -20;
			step(other, fOther);
			
			// Pravila igre
			if (phase == Phase.RED) {
				if (player.x + carHalf > stopLine) {
					phase = Phase.FAILED;               // Prošao si na crveno
					tFailed = t;
				} else if (t >= tGreen) {
					phase = Phase.GREEN;
				}
			}
			if (phase == Phase.GREEN) {
				if (!started && gas && !brake) {
					started = true;
					reaction = t - tGreen;
				}
				if (player.x > 450) {
					phase = Phase.DONE;
				}
			}
		}
		
		t += intervalTick;
	}
	
	
	void updateTo(double time) {
		while (t + intervalTick <= time) {
			update();
		}
	}
	
	
	// Da li auto iza trenutno ablenduje (svetla trepću 3 puta u sekundi).
	boolean isFlashing() {
		return phase == Phase.GREEN && !started
				&& t - tGreen > reactionLimit
				&& ((int) (t * 6)) % 2 == 0;
	}
	
	
	void drawCar(View view, Car car, Color color, boolean flashing) {
		view.stateStore();
		view.addTransformation(Transformation.translation(xy(car.x, 0)));
		
		// Snop svetla od ablendovanja
		if (flashing) {
			view.setFill(Color.hsb(55, 0.3, 1.0, 0.5));
			view.fillPolygon(xy(40, 12), xy(160, 45), xy(160, -45), xy(40, -12));
		}
		
		// Točkovi
		view.setFill(Color.gray(0.12));
		view.fillBox(xy(-30, -25), xy(20, 50));
		view.fillBox(xy( 15, -25), xy(20, 50));
		
		// Karoserija
		view.setFill(color);
		view.fillBox(xy(-40, -20), xy(80, 40));
		
		// Krov i vetrobran
		view.setFill(Color.hsb(200, 0.25, 0.35));
		view.fillBox(xy(-5, -15), xy(10, 30));
		view.setFill(Color.hsb(200, 0.3, 0.9));
		view.fillBox(xy(5, -15), xy(20, 30));
		
		// Farovi
		view.setFill(flashing ? Color.hsb(55, 0.9, 1.0) : Color.hsb(55, 0.3, 0.8));
		view.fillCircleCentered(xy(38,  14), 5);
		view.fillCircleCentered(xy(38, -14), 5);
		
		// Stop svetla (jako sijaju kad kočimo)
		view.setFill(car.brakeLights ? Color.hsb(0, 0.9, 1.0) : Color.hsb(0, 0.7, 0.35));
		view.fillBox(xy(-40,   8), xy(5, 10));
		view.fillBox(xy(-40, -18), xy(5, 10));
		
		view.stateRestore();
	}
	
	
	void drawTrafficLight(View view) {
		double x = stopLine + 30;
		
		view.setFill(Color.gray(0.3));
		view.fillBox(xy(x - 4, 50), xy(8, 60));                // Stub
		view.setFill(Color.gray(0.08));
		view.fillBox(xy(x - 25, 110), xy(50, 130));            // Kućište
		
		boolean green = phase == Phase.GREEN || phase == Phase.DONE;
		
		view.setFill(green ? Color.hsb(0, 0.6, 0.25) : Color.hsb(0, 0.9, 1.0));        // Crveno
		view.fillCircleCentered(xy(x, 215), 17);
		view.setFill(Color.hsb(55, 0.5, 0.25));                                          // Žuto (uvek ugašeno)
		view.fillCircleCentered(xy(x, 175), 17);
		view.setFill(green ? Color.hsb(120, 0.8, 0.9) : Color.hsb(120, 0.5, 0.2));      // Zeleno
		view.fillCircleCentered(xy(x, 135), 17);
	}
	
	
	// Policijsko svetlo: ceo ekran naizmenično treperi crveno i plavo (5 promena u sekundi).
	void drawPoliceLights(View view) {
		if (phase != Phase.FAILED || t - tFailed > policeDuration) {
			return;
		}
		boolean red = ((int) (t * 5)) % 2 == 0;
		view.setFill(red ? Color.hsb(0, 0.9, 1.0, 0.35) : Color.hsb(230, 0.9, 1.0, 0.35));
		view.fillBox(xy(-400, -400), xy(800, 800));
	}
	
	
	String message() {
		if (phase == Phase.WAIT) {
			return "Sačekaj...";
		}
		if (phase == Phase.RED) {
			return "Crveno! Koči (levi klik).";
		}
		if (phase == Phase.GREEN) {
			if (started) {
				return String.format("Reakcija: %.2f s", reaction);
			}
			if (t - tGreen > reactionLimit) {
				return "Ablenduju ti! Gas (desni klik)!";
			}
			return "Zeleno! Gas (desni klik)!";
		}
		if (phase == Phase.DONE) {
			String s = String.format("Reakcija: %.2f s.", reaction);
			if (reaction > reactionLimit) {
				s += " Ablendovali su ti.";
			}
			return s + " ENTER za novu igru.";
		}
		return "Prošao si na crveno! ENTER za novu igru.";
	}
	
	
	@Override
	public void draw(View view) {
		DrawingUtils.clear(view, Color.hsb(110, 0.5, 0.35));
		
		updateTo(time);
		
		// Put i ivične linije
		view.setFill(Color.gray(0.25));
		view.fillBox(xy(-400, -50), xy(800, 100));
		view.setFill(Color.WHITE);
		view.fillBox(xy(-400,  44), xy(800, 4));
		view.fillBox(xy(-400, -48), xy(800, 4));
		
		// Linija ispred semafora
		view.fillBox(xy(stopLine, -50), xy(10, 100));
		
		drawTrafficLight(view);
		
		if (phase != Phase.WAIT) {
			drawCar(view, other,  Color.hsb(40, 0.8, 0.9),   isFlashing());
			drawCar(view, player, Color.hsb(210, 0.7, 0.85), false);
		}
		
		drawPoliceLights(view);
		
		DrawingUtils.drawInfoText(view, message());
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