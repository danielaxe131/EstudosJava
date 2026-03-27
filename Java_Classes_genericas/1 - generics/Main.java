
public class Main {

	public static void main(String[] args) {
		
		Classe <String> String = new Classe<>("ola");
		Classe <Integer> Int = new Classe<>(5);
		Classe <Pessoa> pessoa = new Classe<>(new Pessoa("maria",22));
		
		
		System.out.println(String.getdado());
		System.out.println(Int.getdado());
		System.out.println(pessoa.getdado());
		
		
	}

}
