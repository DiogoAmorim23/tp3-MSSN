package fractals;

import processing.core.PApplet;
import setup.IProcessingApp;

public class LSystemApp implements IProcessingApp {

	private LSystem lsys;
	private double[] window = {-1, 1, 0, 15}
	private float[] viewport = {0.1f, 0.1f, 0.8f, 0.8f};
	private double[] startingPos = {0, 0};
	private SubPlot plt;
	private Turtle turtle;

	@Override
	public void setup(PApplet p) {
		plt = new SubPlot(window, viewport, p.width, p.height);
		Rule[] rules = new Rule[2];
		rules[0] = new Rule('X', "F+[[X]-X]-F[-FX]+X");
		rules[1] = new Rule('B', "BC");

		lsys = new LSystem("X", rules);
		turtle = new Turtle(10, PApplet.radians(25));
	}

	@Override
	public void draw(PApplet p) {
		float[] bb = plt.getBoundingBox();
		p.rect(bb[0], bb[1], bb[2], bb[3]);
		turtle.setPose(startingPos, PApplet.radians(90), p, plt);
		turtle.render(lsys, p, plt);
	}

	@Override
	public void mousePressed(PApplet p) {
		System.out.println(lsys.getSequence());
		lsys.nextGeneration();
	}

	@Override
	public void keyPressed(PApplet p) {
	
	}
}