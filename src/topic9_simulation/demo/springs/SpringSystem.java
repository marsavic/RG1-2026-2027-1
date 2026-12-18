package topic9_simulation.demo.springs;

import xyz.marsavic.drawingfx.gadgets.annotations.GadgetDouble;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetDoubleLogarithmic;
import xyz.marsavic.drawingfx.gadgets.annotations.GadgetVector;
import xyz.marsavic.geometry.Vector;

import java.util.HashSet;
import java.util.Set;

import static xyz.marsavic.geometry.Vector.*;


public class SpringSystem {

	@GadgetDoubleLogarithmic(p = 1e-5, q = 1)
	Double timeTickInterval = 0.001;
	
	private double timeLastUpdate;

	Set<Node> nodes = new HashSet<>();
	Set<Spring> springs = new HashSet<>();
	
	@GadgetVector
	Vector gravity = ZERO;
	
	@GadgetDouble(p = 0, q = 10)
	double friction = 0.0;
	
	
	
	public SpringSystem(double time) {
		this.timeLastUpdate = time;
	}
	
	
	public void addNode(Node node) {
		nodes.add(node);
	}
	
	
	public void addNodes(Node... nodes) {
		for (Node node : nodes) {
			addNode(node);
		}
	}
	
	
	public void addSpring(Spring spring) {
		springs.add(spring);
		for (Node n : spring.endpoints) {
			n.springs.add(spring);
		}
	}
	
	
	private void update() {
		timeLastUpdate += timeTickInterval;
		
		nodes.parallelStream().forEach(node -> {
			if (!node.fixed) {
				node.f = ZERO;
				for (Spring spring : node.springs) {
					Node nodeOther = spring.endpoints.other(node);
					
					double d = node.p.distanceTo(nodeOther.p);
					double t = spring.tensionFunction.apply(d);
					Vector f = (t == 0) ? ZERO : nodeOther.p.sub(node.p).normalizedTo(t);
					node.f = node.f.add(f);
				}
			}
		});
		
		nodes.parallelStream().forEach(node -> {
			if (!node.fixed) {
				Vector a = node.f.div(node.mass).add(gravity);
				double speed = node.v.length();
				if (speed > 0) {
					a = a.sub(node.v.normalizedTo(friction*speed));
				}

				
				node.v = node.v.add(a.mul(timeTickInterval));
				node.p = node.p.add(node.v.mul(timeTickInterval)).add(a.mul(timeTickInterval*timeTickInterval/2));
			}
		});
	}
	
	
	public void updateTo(double time) {
		while (timeLastUpdate + timeTickInterval <= time) {
			update();
		}
	}
}
