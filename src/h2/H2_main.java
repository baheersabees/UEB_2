package h2;

public class H2_main {
	public static void main(String[] args) {
		int i=10, j=2, k=5, min=i, max=i;
		
		if (i > j) {
			max = i;
			min = j;
		} else {
			max = j;
			min = i;
		}
		
		if (k > max) {
			max = k;
		} else if (k < min) {
			min = k;
		}
		System.out.println("Der min Wert: " + min);
		System.out.println("Der max Wert: " + max);
	}
}
