public class Comercial extends Imovel{
    private enum TiposComerciais {
        LOJA, SALA, GALPAO;
    }

    private TiposComerciais tipoImovel;
    private int qtdBanheiros;
    private int vagasEstacionamento;

    public Comercial(String tituloImovel, String endereco, double valorAluguel, Double areaTotal,
                     TiposComerciais tipoImovel, int qtdBanheiros, int vagasEstacionamento) {
        super(tituloImovel, endereco, valorAluguel, areaTotal);
        this.tipoImovel = tipoImovel;
        this.qtdBanheiros = qtdBanheiros;
        this.vagasEstacionamento = vagasEstacionamento;
    }
    public Comercial(String tituloImovel, String endereco, double valorAluguel,
                     TiposComerciais tipoImovel, int qtdBanheiros, int vagasEstacionamento) {
        this(tituloImovel, endereco, valorAluguel, null,
                tipoImovel, qtdBanheiros, vagasEstacionamento);
    }
}
