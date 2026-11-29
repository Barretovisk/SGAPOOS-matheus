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
}
