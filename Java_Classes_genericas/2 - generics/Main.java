
public class Main {

	public static void main(String[] args) {
		
			Produto<Integer> p1 = new Produto<>(101, 9.90, "2024-01-01", "2025-01-01");

	        Produto<String> p2 = new Produto<>("Cento_e_um", 49.90, "2024-06-01", "2026-06-01");

	        System.out.println(p1);
	        System.out.println(p2);
	    }
	}


