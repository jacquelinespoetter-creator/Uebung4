package h1;

public class H1_main {

	public static void main(String[] args) {
		int zone = 2;
		double price = 10;

		switch (zone) {

		case 1:
			price = 2.00;
			break;
		case 2:
			price = 2.00 + 0.35;
			break;
		case 3:
			price = 2.00 + 0.5;
			break;
		case 4:
			price = 2.00 + 0.5;
			break;
		case 5:
			price = 2.00 + 0.7;
			break;

		default:
			price = 4.00;

		}

		System.out.println("Gesamter Preis:" + " "+ price + " €");
		System.out.println("Ticket Zone:" + " " + zone);
	}

}
