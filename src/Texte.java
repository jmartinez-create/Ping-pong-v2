
public class Texte implements Runnable {
	String nom;

	public Texte(String nom) {
		this.nom = nom;
	}
	
	public void run() {
		for (int i = 0; i < 3000; i++) {
			System.out.println("Thread " + nom + ":" + i);
		}
		System.out.println("Finalitzant thread " + nom);
	}

}
