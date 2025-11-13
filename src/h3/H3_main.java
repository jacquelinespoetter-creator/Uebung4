package h3;

public class H3_main {

	public static void main(String[] args) {

		final float TEST_VALUE_C = 14.2f;

		float celsiusFloat = TEST_VALUE_C;
		float fahrenheitFloat;

		double celsiusDouble = TEST_VALUE_C;
		double fahrenheitDouble;

		fahrenheitFloat = celsiusFloat * (9.0f / 5.0f) + 32.0f;

		fahrenheitDouble = celsiusDouble * (9.0 / 5.0) + 32.0;

		System.out.println("Startwert Celsius: " + TEST_VALUE_C);
		System.out.println("Celsius (float):    " + celsiusFloat);
		System.out.println("Fahrenheit (float): " + fahrenheitFloat);
		System.out.println("Celsius (double):   " + celsiusDouble);
		System.out.println("Fahrenheit (double):" + fahrenheitDouble);

	}
}