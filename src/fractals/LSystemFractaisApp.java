package fractals;

import processing.core.PApplet;
import setup.IProcessingApp;
import tools.SubPlot;

// Exercicio C1 - dois fractais feitos com L-Systems
// Tecla 1 = Curva de Koch
// Tecla 2 = Triangulo de Sierpinski
// Clique do rato = proxima geracao
public class LSystemFractaisApp implements IProcessingApp {

	private LSystem lsys;
	private Turtle turtle;
	private double[] window = {-0.1, 1.1, -0.1, 1.0};
	private float[] viewport = {0.1f, 0.1f, 0.8f, 0.8f};
	private double[] startingPos = {0, 0};
	private SubPlot plt;

	// fator para encolher o passo da turtle em cada geracao
	private float escala;

	// numero maximo de geracoes (para nao ficar muito lento)
	private int maxGeracoes = 6;

	// qual o fractal escolhido (1 ou 2)
	private int fractal = 1;

	@Override
	public void setup(PApplet p) {
		plt = new SubPlot(window, viewport, p.width, p.height);
		criarFractal();
	}

	private void criarFractal() {
		if (fractal == 1) {
			// Curva de Koch: cada segmento e trocado por 4 segmentos 3 vezes mais pequenos
			Rule[] rules = new Rule[1];
			rules[0] = new Rule('F', "F-F++F-F");
			lsys = new LSystem("F", rules);
			turtle = new Turtle(1, PApplet.radians(60));
			escala = 1f / 3;
		}
		else {
			// Triangulo de Sierpinski: F e G andam os dois em frente
			Rule[] rules = new Rule[2];
			rules[0] = new Rule('F', "F-G+F+G-F");
			rules[1] = new Rule('G', "GG");
			lsys = new LSystem("F-G-G", rules);
			turtle = new Turtle(1, PApplet.radians(120));
			escala = 0.5f;
		}
	}

	@Override
	public void draw(PApplet p, float dt) {
		p.background(255);

		p.fill(0);
		p.text("Geracao: " + lsys.getGeneration() + "   (clique = proxima geracao, 1 = Koch, 2 = Sierpinski)", 10, 20);

		p.noFill();
		turtle.setPose(startingPos, 0, p, plt);
		turtle.render(lsys, p, plt);
	}

	@Override
	public void mousePressed(PApplet p) {
		if (lsys.getGeneration() < maxGeracoes) {
			lsys.nextGeneration();
			turtle.scaling(escala);
		}
	}

	@Override
	public void keyPressed(PApplet p) {
		if (p.key == '1') fractal = 1;
		if (p.key == '2') fractal = 2;
		criarFractal();
	}
}
