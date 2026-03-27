
import java.util.ArrayList;
import java.util.List;

public class Busca<V> {
    private List<Chave<V>> lista = new ArrayList<>();

    public boolean add(String chave, V valor) {
        for (Chave<V> par : lista) {
            if (par.getChave().equals(chave)) {
                System.out.println("Chave '" + chave + "' já existe. Não inserido.");
                return false;
            }
        }
        lista.add(new Chave<>(chave, valor));
        System.out.println("Inserido: " + chave + " -> " + valor);
        return true;
    }

    public Chave<V> buscar(String chave) {
        for (Chave<V> par : lista) {
            if (par.getChave().equals(chave)) {
                return par;
            }
        }
        return null;
    }
}
