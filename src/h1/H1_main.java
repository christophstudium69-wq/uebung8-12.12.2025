package h1;

public class H1_main {
	public static void main(String[] args) {
		Bruch b1 = new Bruch(96, 27);
		System.out.println("Before Shorten:  " + b1.zaehler + "/" + b1.nenner);
		b1.shorten();
		System.out.println("After Shorten:   " + b1.zaehler + "/" + b1.nenner);
		System.out.println();
		b1.hasSameValueAs(b1);
		System.out.println("Has Shorten same value as Before?: " + b1.hasSameValueAs(b1));
	}
}
