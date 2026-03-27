

public class Produto <P>{
	
	private P id;
    private double valor;
    private String dataFabricacao;
    private String dataVencimento;
    
	public Produto(P id, double valor, String dataFabricacao, String dataVencimento) {
		this.id = id;
		this.valor = valor;
		this.dataFabricacao = dataFabricacao;
		this.dataVencimento = dataVencimento;
	}

	public double getValor() {
		return valor;
	}

	public String getDataFabricacao() {
		return dataFabricacao;
	}

	public String getDataVencimento() {
		return dataVencimento;
	}
    
    public P getId() { return id; }

    public String toString() {
        return "Produto{id=" + id +
               ", valor=" + valor +
               ", fabricacao=" + dataFabricacao +
               ", vencimento=" + dataVencimento ;
    }
	
}

