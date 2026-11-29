public class Inquilino extends Pessoa {

    private Double rendaMensal;
    private Boolean nomeLimpo;

    public Inquilino(String nome, String cpf, String telefone, Double rendaMensal,  Boolean nomeLimpo){
        super(nome, cpf, telefone);
        this.rendaMensal = rendaMensal;
        this.nomeLimpo = nomeLimpo;
    }
    public Inquilino(String nome, String cpf, String telefone){
        this(nome, cpf, telefone, null, null);
    }

    public Double getRendaMensal(){
        return rendaMensal;
    }
    public void setRendaMensal(Double rendaMensal){
        this.rendaMensal = rendaMensal;
    }
    public Boolean getNomeLimpo(){
        return nomeLimpo;
    }
    public void setNomeLimpo(Boolean nomeLimpo){
        this.nomeLimpo = nomeLimpo;
    }

}
