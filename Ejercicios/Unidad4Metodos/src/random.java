public class random {

	public static void main(String[] args) {
		System.out.println(num0y10());
		System.out.println(rango10(40));
	}

//_______________________________________________________

	public static int num0y10() {
		int num = (int) (11 * Math.random());
		return num;
	}

//_______________________________________________________

	public static int rango10(int x) {
		int num = x + num0y10();
		return num;
	}


}