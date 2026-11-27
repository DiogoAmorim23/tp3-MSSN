package setup;
import ca.TestGOL;
import ca.TestCA;
import dla.DLA;
import chaos.ChaosGameApp;
import fractals.LSystemFractaisApp;
import processing.core.PApplet;

public class ProcessingSetup extends PApplet {
	
	public static IProcessingApp app;
	private int lastUpdate;

	@Override
	public void settings() {
		size(800, 600);
	}
	
	@Override
	public void setup() {
		app.setup(this);
		lastUpdate = millis();
	}
	
	@Override
	public void draw() {
		int now    = millis();
		float dt   = (now - lastUpdate)/1000f;
		lastUpdate = now;
		app.draw(this, dt);
	}
	
	@Override
	public void mousePressed() {
		app.mousePressed(this);
	}

	@Override
	public void keyPressed() {
		app.keyPressed(this);
	}

	@Override
	public void keyReleased() {
		app.keyReleased(this);
	}
	
	public static void main(String[] args) {
		// app = new Hello();
		// app = new TestCA(); 
		// app = new DLA(); // DESCOMENTAR PARA CORRER O DLA
		// app = new TestGOL(); // DESCOMENTAR PARA CORRER O JOGO DA VIDA
		// app = new ChaosGameApp(); // DESCOMENTAR PARA CORRER O JOGO DO CAOS (B1)
		app = new LSystemFractaisApp(); // DESCOMENTAR PARA CORRER OS FRACTAIS L-SYSTEM (C1)
		PApplet.main(ProcessingSetup.class);
	}
	
}
