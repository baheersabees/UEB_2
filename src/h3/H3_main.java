package h3;

public class H3_main {
	public static void main(String[] args) {
		int i=140, j=150, k=-10;
		boolean ad_1, ad_2, ad_3;
		
		ad_1 = i > j;
		ad_2 = i > 200;
		ad_3 = j > 100;
		
		if (ad_1 && !ad_2 && !ad_3) {
			k = 1;
		} else if (ad_1 && ad_2 && !ad_3) {
			k = 2;
		} else if (ad_1 && ad_2 && ad_3) {
			k = 3;
		} if (!ad_1 && !ad_2 && !ad_3) {
			k = 4;
		}
		
		System.out.println("Die ausdrücke sind folgend: "+ ad_1 + " "+ ad_2 + " " + ad_3);
		System.out.println("Der Wert von K beträgt: "+ k);
	}
}
