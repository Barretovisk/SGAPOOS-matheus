public class Residencial extends Imovel {
    private enum TiposResidenciais{
        APARTAMENTO, CASA, KITNET;
    }

    private TiposResidenciais tipoImovel;
    private int qtdQuartos;
    private int qtdBanheiros;
    private int qtdVagasGaragem;
    private String descCompleta;

    public Residencial(String tituloImovel, String endereco, double valorAluguel, Double areaTotal,
                       TiposResidenciais tipoImovel, int qtdQuartos, int qtdBanheiros, int qtdVagasGaragem, String descCompleta) {
        super(tituloImovel, endereco, valorAluguel, areaTotal);
        this.tipoImovel = tipoImovel;
        this.qtdQuartos = qtdQuartos;
        this.qtdBanheiros = qtdBanheiros;
        this.qtdVagasGaragem = qtdVagasGaragem;
        this.descCompleta = descCompleta;
    }
    public Residencial(String tituloImovel, String endereco, double valorAluguel,
                       TiposResidenciais tipoImovel, int qtdQuartos, int qtdBanheiros, int qtdVagasGaragem, String descCompleta) {
        this(tituloImovel, endereco, valorAluguel, null,
                tipoImovel, qtdQuartos, qtdBanheiros, qtdVagasGaragem, descCompleta);
    }

    public TiposResidenciais getTipoImovel() {
        return tipoImovel;
    }
    public void setTipoImovel(TiposResidenciais tipoImovel) {
        this.tipoImovel = tipoImovel;
    }
    public int getQtdQuartos() {
        return qtdQuartos;
    }
    public void setQtdQuartos(int qtdQuartos) {
        this.qtdQuartos = qtdQuartos;
    }
    public int getQtdBanheiros() {
        return qtdBanheiros;
    }
    public void setQtdBanheiros(int qtdBanheiros) {
        this.qtdBanheiros = qtdBanheiros;
    }
    public int getQtdVagasGaragem() {
        return qtdVagasGaragem;
    }

}
