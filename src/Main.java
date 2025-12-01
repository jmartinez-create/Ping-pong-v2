
public class Main {
	public static void main(String[] args) {
		Texte ping = new Texte("Ping");
		Texte pong = new Texte("Pong");
		
		Thread a= new Thread(ping);
		Thread b= new Thread(pong);
		a.start();
		b.start();
		
	}
}
