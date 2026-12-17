package Interfaces;

interface Message {
	void show();
}

interface Square {
	int calculate(int a);
}

interface Addition {
	int add(int a, int b);
}

interface Calculator {
	int multiply(int a, int b);
}

public class Main {

	public static void main(String[] args) {

		Message m = () -> System.out.println("Hello We are here in the first lambda expresssion");
		m.show();

		Square s = a -> a * a;
		System.out.println(s.calculate(5));

		
		Addition ad = (a, b) -> { int result = a + b;
		                             return result;
				                                  };
		System.out.println(ad.add(5, 7));

		
		Calculator cal = (a, b) -> a * b;
		System.out.println(cal.multiply(6, 8));
	}

}
