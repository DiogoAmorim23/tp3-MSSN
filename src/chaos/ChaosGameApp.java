package chaos;

import processing.core.PApplet;
import setup.IProcessingApp;
import tools.SubPlot;

// Exercicio B1 - Jogo do Caos com 3 vertices (triangulo)
public class ChaosGameApp implements IProcessingApp {

	private double[] window = {0, 1, 0, 1};
	private float[] viewport = {0.1f, 0.1f, 0.8f, 0.8f};
	private SubPlot plt;

	// vertices do triangulo A, B e C (coordenadas do mundo)
	private double[][] vertices = {{0, 0}, {1, 0}, {0.5, 0.866}};

	// uma cor para cada vertice (vermelho, verde, azul)
	private int[][] cores = {{255, 0, 0}, {0, 160, 0}, {0, 0, 255}};

	// ponto atual X
	private double[] x;

	// quantos pontos desenhamos em cada frame
	private int pontosPorFrame = 500;

	// total de pontos desenhados
	private int total;

	@Override
	public void setup(PApplet p) {
		plt = new SubPlot(window, viewport, p.width, p.height);
		reiniciar(p);
	}

	private void reiniciar(PApplet p) {
		p.background(255);
		total = 0;

		// ponto inicial no interior do triangulo (centro do triangulo)
		x = new double[2];
		x[0] = (vertices[0][0] + vertices[1][0] + vertices[2][0]) / 3;
		x[1] = (vertices[0][1] + vertices[1][1] + vertices[2][1]) / 3;

		// desenhar os vertices
		p.fill(0);
		p.noStroke();
		for (int i = 0; i < vertices.length; i++) {
			float[] pp = plt.getPixelCoord(vertices[i]);
			p.circle(pp[0], pp[1], 8);
		}
	}

	@Override
	public void draw(PApplet p, float dt) {
		for (int n = 0; n < pontosPorFrame; n++) {
			// sortear um dos vertices (T)
			int k = (int) p.random(vertices.length);
			double[] t = vertices[k];

			// novo X fica a meio caminho entre X e T
			x[0] = x[0] + 0.5 * (t[0] - x[0]);
			x[1] = x[1] + 0.5 * (t[1] - x[1]);

			// pintar o ponto com a cor do vertice sorteado
			// os primeiros pontos nao se pintam porque ainda nao estao no atrator
			if (total > 20) {
				float[] pp = plt.getPixelCoord(x);
				p.stroke(cores[k][0], cores[k][1], cores[k][2]);
				p.point(pp[0], pp[1]);
			}
			total++;
		}

		// mostrar o numero de pontos
		p.noStroke();
		p.fill(255);
		p.rect(0, 0, 250, 30);
		p.fill(0);
		p.text("Pontos: " + total + "   (r = reiniciar)", 10, 20);
	}

	@Override
	public void mousePressed(PApplet p) {
	}

	@Override
	public void keyPressed(PApplet p) {
		if (p.key == 'r') reiniciar(p);
	}
}
