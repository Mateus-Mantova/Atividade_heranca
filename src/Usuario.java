import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private String email;
    private String cpf;
    private List<Corrida> historico;

    public Usuario(String nome, String email, String cpf) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.historico = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarCorrida(Corrida corrida) {
        historico.add(corrida);
    }

    public void listarHistorico() {
        System.out.println("Histórico de corridas de " + nome + ":");
        for (Corrida c : historico) {
            System.out.printf("- Corrida de R$%.2f%n", c.getValor());
        }
    }
}