public class Chave<V> {
    private String chave;
    private V valor;

    public Chave(String chave, V valor) {
        this.chave = chave;
        this.valor = valor;
    }

    public String getChave() { return chave; }
    public V getValor() { return valor; }

    public String toString() {
        return "[chave='" + chave + "', valor=" + valor + "]";
    }
}
