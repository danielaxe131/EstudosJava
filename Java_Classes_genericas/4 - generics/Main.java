public class Main {
    public static void main(String[] args) {
        
    	 Busca<Integer> busca = new Busca<>();

      
         busca.add("idade", 25);        
         busca.add("pontos", 100);      
         busca.add("nivel", 3);          

         busca.add("idade", 99);        

         System.out.println();


         Chave<Integer> resultado = busca.buscar("pontos");
         if (resultado != null)
             System.out.println("Encontrado: " + resultado);

         Chave<Integer> naoAchado = busca.buscar("chave");
         if (naoAchado == null)
             System.out.println("Chave não encontrada.");

    }
}

