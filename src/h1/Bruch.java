package h1;

public class Bruch {
	public int zaehler;
	public int nenner;
	
	public Bruch(int zaehler, int nenner) {
		if (nenner == 0) {
			throw new IllegalArgumentException("Nenner darf nicht 0 sein.");
		}
		this.zaehler = zaehler;
		this.nenner = nenner;
	}									//Größter gemeinsamer Teiler:
	private int ggT(int x, int y) {			
		x = Math.abs(x);
		y = Math.abs(y);
		
		while (y != 0) {
			int rest = x % y;
			x = y;
			y = rest;	
		}
		return x;
	}									//Bruch kürzen:
	public void shorten() {
		int g = ggT(zaehler, nenner);
		this.zaehler /= g; 
		this.nenner /= g;
	}									//Same value?
	public boolean hasSameValueAs(Bruch b) {
		return this.zaehler * b.nenner == this.nenner * b.zaehler;
	}
}

//		if (this.nenner / this.zaehler == nenner / zaehler)
//			return true;
//			return false;

//		this.zaehler = zaehler;
//		if (x >= 0 && y >= 0 && x % 1 == 0 && y % 1 == 0 && x > y) {
//			int a = x;
//			int b = y;