public abstract class Imovel {
    private static int proximoCodigo = 1;
    private final int codigo;
    private boolean disponivel = true;
    private String tituloImovel;
    private String endereco;
    private Double areaTotal;
    private double valorAluguel;
    private String descCompleta;

    protected Imovel(String tituloImovel, String endereco, double valorAluguel, Double areaTotal){
        this.codigo = proximoCodigo++;
        this.tituloImovel = tituloImovel;
        this.endereco = endereco;
        this.areaTotal = areaTotal;
        this.valorAluguel = valorAluguel;
    }
    protected Imovel(String tituloImovel, String endereco, double valorAluguel){
        this(tituloImovel, endereco, valorAluguel, null);
    }

    public int getCodigo(){
        return codigo;
    }

    public String getTituloImovel() {
        return tituloImovel;
    }
    public void setTituloImovel(String tituloImovel) {
        this.tituloImovel = tituloImovel;
    }

    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Double getAreaTotal() {
        return areaTotal;
    }
    public void setAreaTotal(Double areaTotal) {
        this.areaTotal = areaTotal;
    }

    public double getValorAluguel() {
        return valorAluguel;
    }
    public void setValorAluguel(double valorAluguel) {
        this.valorAluguel = valorAluguel;
    }

    public boolean isDisponivel() {
        return disponivel;
    }
    public void setAlugado(){
        this.disponivel = false;
    }
    public void setDisponivel(){
        this.disponivel = true;
    }
    public String getDescCompleta() {
        return descCompleta;
    }
    public void setDescCompleta(String descCompleta) {
        this.descCompleta = descCompleta;
    }
}
