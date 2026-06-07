public class Personagem {
    private String nome;
    private String classePersonagem;
    private int nivel;
    private int pontosDeVida;
    private String tipoArma;

    public Personagem(String nome, String classePersonagem, int nivel, int pontosDeVida, String tipoArma) {
        this.nome = nome;
        this.classePersonagem = classePersonagem;
        this.nivel = nivel;
        this.pontosDeVida = pontosDeVida;
        this.tipoArma = tipoArma;
    }

    public String getNome() {
        return nome;
    }

    public String getClassePersonagem() {
        return classePersonagem;
    }

    public int getNivel() {
        return nivel;
    }

    public int getPontosDeVida() {
        return pontosDeVida;
    }

    public String getTipoArma() {
        return tipoArma;
    }

    public String toString() {
        return "Nome: " + nome
                + "\nClasse: " + classePersonagem
                + "\nNivel: " + nivel
                + "\nPontos de vida: " + pontosDeVida
                + "\nTipo de arma: " + tipoArma;
    }
}
