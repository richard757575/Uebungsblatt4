package h1;

public class H1_main {
	public static void main(String[] args) {
		
		int zone = 0;
		double price = 1;
		
		
		
		price = 2;
		
		switch(zone) {
		case 1:
		break;
		
		case 2:
			price = 2.35;
		break;
		
		case 3:
		case 4:
			price = 2.85;
		break;
		
		case 5:
			price = 3.55;
		break;
		
		default:
			price = 4;
		}
	}
}
