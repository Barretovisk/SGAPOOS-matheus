public abstract class Pessoa {
    private String nome;
    private final String cpf;
    private String telefone;

    protected Pessoa(String nome, String cpf, String telefone) {
        setNome(nome);
        this.cpf = cpf;
        this.telefone = telefone;
    }

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome.toUpperCase();
    }

    public String getCpf(){
        return cpf;
    }

    public String getTelefone(){
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
