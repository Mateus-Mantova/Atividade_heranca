public class Avaliacao {
    private String nomeUsuario;
    private int nota;
    private String comentario;

    public Avaliacao(String nomeUsuario, int nota, String comentario) {
        this.nomeUsuario = nomeUsuario;
        this.nota = nota;
        this.comentario = comentario;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public int getNota() {
        return nota;
    }

    public String getComentario() {
        return comentario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public void exibir() {
        System.out.println("Usuário: " + nomeUsuario);
        System.out.println("Nota: " + nota);
        System.out.println("Comentário: " + comentario);
    }
}