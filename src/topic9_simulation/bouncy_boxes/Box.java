package topic9_simulation.bouncy_boxes;

import javafx.scene.paint.Color;
import xyz.marsavic.geometry.Vector;


public abstract class Box {
	public abstract Vector getPosition(double time); // Vraća poziciju u trenutku time. 
	public abstract Vector getVelocity(double time); // Vraća brzinu u trenutku time.
	public abstract Color getColor();                // Vraća boju.
}
