import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Imobiliaria {

    private List<Pessoa> pessoas;
    private List<Imovel> imoveis;
    private Map<Integer, Contrato> contratos;
    private List<Repasse> repasses;

    public Imobiliaria() {
        this.pessoas = new ArrayList<>();
        this.imoveis = new ArrayList<>();
        this.contratos = new TreeMap<>();
        this.repasses = new ArrayList<>();
    }

    public void cadastrarPessoa(Pessoa pessoa) {
        if (pessoa == null) {
            throw new IllegalArgumentException("Pessoa tem que ter valor");
        }
        if (pessoa.getCpf() == null || pessoa.getCpf().isEmpty()) {
            throw new IllegalArgumentException("Precisa do CPF");
        }
        for (Pessoa p : this.pessoas) {
            if (p.getCpf().equals(pessoa.getCpf())) {
                throw new IllegalArgumentException("Ja tem uma pessoa com esse CPF " + pessoa.getCpf());
            }
        }
        this.pessoas.add(pessoa);
    }

    public void cadastrarImovel(Imovel imovel) {
        if (imovel == null) {
            throw new IllegalArgumentException("Imovel tem que ter valor");
        }
        this.imoveis.add(imovel);
    }

    public Contrato criarContrato(Imovel imovel, List<Inquilino> inquilinos, Garantia garantia,
                                  LocalDate inicio, int prazoMeses, double taxa) {
        if (imovel == null || garantia == null || inicio == null) {
            throw new IllegalArgumentException("Coloque imovel, garantia e data de início");
        }
        if (inquilinos == null || inquilinos.isEmpty()) {
            throw new IllegalArgumentException("Contrato precisa de um inquilino");
        }
        if (prazoMeses <= 0) {
            throw new IllegalArgumentException("O prazo não pode ser zero");
        }
        if (!imovel.isDisponivel()) {
            throw new IllegalStateException("Imovel já alugado");
        }
        for (Inquilino inquilino : inquilinos) {
            if (inquilino.getNomeLimpo() == null) {
                throw new IllegalArgumentException("Nao sabe se o" + inquilino.getNome() + " tem o nome limpo");
            }
            if (!inquilino.getNomeLimpo()) {
                throw new IllegalArgumentException("O inquilino " + inquilino.getNome() + " está com o nome sujo");
            }
        }
        if (!garantia.validarGarantia(imovel.getValorAluguel())) {
            throw new IllegalArgumentException("Essa garantia não serve para o valor do aluguel");
        }

        Contrato contrato = new Contrato(imovel, inquilinos, garantia, inicio, prazoMeses, taxa);
        imovel.setAlugado();
        this.contratos.put(contrato.getNumero(), contrato);
        return contrato;
    }

    public Pagamento registrarPagamento(Contrato contrato, int parcela, LocalDate data) {
        if (contrato == null) {
            throw new IllegalArgumentException("Cotrato não pode ser zero");
        }
        return contrato.registrarPagamento(parcela, data);
    }

    public List<Repasse> realizarRepasse(Contrato contrato, int parcela, LocalDate data) {
        if (contrato == null) {
            throw new IllegalArgumentException("Contrato não pode ser zero");
        }
        List<Repasse> novos = contrato.gerarRepasses(parcela, data);
        this.repasses.addAll(novos);
        return novos;
    }

    public void reajustarContrato(Contrato contrato, double percentual, LocalDate data) {
        if (contrato == null) {
            throw new IllegalArgumentException("Contrato não pode ser zero");
        }
        contrato.reajustar(percentual, data);
    }

    public void encerrarContrato(Contrato contrato, LocalDate data) {
        if (contrato == null) {
            throw new IllegalArgumentException("Contrato não pode ser zero");
        }
        contrato.encerrar(data);
    }

    public List<Imovel> listarImoveis() {
        return new ArrayList<>(this.imoveis);
    }

    public List<Imovel> listarImoveis(boolean disponivel) {
        List<Imovel> lista = new ArrayList<>();
        for (Imovel imovel : this.imoveis) {
            if (imovel.isDisponivel() == disponivel) {
                lista.add(imovel);
            }
        }
        return lista;
    }

    public List<Contrato> listarContratos() {
        return new ArrayList<>(this.contratos.values());
    }

    public Contrato buscarContrato(int numero) {
        return this.contratos.get(numero);
    }

    public List<Pagamento> listarPagamentos(Contrato contrato) {
        if (contrato == null) {
            throw new IllegalArgumentException("Contrato não pode ser zero");
        }
        return contrato.getPagamentos();
    }

    public List<Contrato> listarInadimplentes(LocalDate hoje) {
        if (hoje == null) {
            throw new IllegalArgumentException("Data não pode ser nula");
        }
        List<Contrato> lista = new ArrayList<>();
        for (Contrato contrato : this.contratos.values()) {
            if (contrato.estaInadimplente(hoje)) {
                lista.add(contrato);
            }
        }
        return lista;
    }

    public List<Repasse> listarRepasses(Proprietario proprietario) {
        if (proprietario == null) {
            throw new IllegalArgumentException("Proprietario tem que existir");
        }
        List<Repasse> lista = new ArrayList<>();
        for (Repasse repasse : this.repasses) {
            if (repasse.getProprietario().equals(proprietario)) {
                lista.add(repasse);
            }
        }
        return lista;
    }
}