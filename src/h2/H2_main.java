package h2;

public class H2_main {

	public static void main(String[] args) {
		boolean x = true;
		boolean y = true;
		boolean a = true;
		boolean b = false;
		boolean c = false;

		int input = 0;

		if (input == 10 || input == 11) {
			x = true;
		}

		else
			x = false;

		if (input == 11 || input == 1) {
			y = true;
		}

		else
			y = false;

		if (x == true && y == true) {
			a = true;
		}

		else
			a = false;

		if (x == true || y != x) {
			b = true;
		}

		else
			b = false;
		
		if (input == 0 || input == 10) {
			c = true;
		}

		else
			c = false;
		
		
		System.out.println("Input = " + input);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
	}

}
