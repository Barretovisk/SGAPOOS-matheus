public class Proprietario extends Pessoa {

    private String chavePix;

    public Proprietario(String nome, String cpf, String telefone, String chavePix){
        super(nome, cpf, telefone);
        this.chavePix = chavePix;
    }

    public String getChavePix(){
        return chavePix;
    }
    public void setChavePix(String chavePix){
        this.chavePix = chavePix;
    }

}
