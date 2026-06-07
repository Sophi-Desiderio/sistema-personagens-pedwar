public class ArvorePersonagens {
    private No raiz;

    public boolean estaVazia() {
        return raiz == null;
    }

    public void inserir(Personagem personagem) {
        if (raiz == null) {
            raiz = new No(personagem);
            System.out.println("Personagem inserido com sucesso.");
        } else {
            raiz = inserirRecursivo(raiz, personagem);
        }
    }

    private No inserirRecursivo(No atual, Personagem personagem) {
        if (atual == null) {
            System.out.println("Personagem inserido com sucesso.");
            return new No(personagem);
        }

        if (personagem.getNivel() < atual.personagem.getNivel()) {
            atual.esquerda = inserirRecursivo(atual.esquerda, personagem);
        } else if (personagem.getNivel() > atual.personagem.getNivel()) {
            atual.direita = inserirRecursivo(atual.direita, personagem);
        } else {
            System.out.println("Ja existe um personagem cadastrado com esse nivel.");
        }

        return atual;
    }

    public Personagem buscar(int nivel) {
        return buscarRecursivo(raiz, nivel);
    }

    private Personagem buscarRecursivo(No atual, int nivel) {
        if (atual == null) {
            return null;
        }

        if (nivel == atual.personagem.getNivel()) {
            return atual.personagem;
        }

        if (nivel < atual.personagem.getNivel()) {
            return buscarRecursivo(atual.esquerda, nivel);
        }

        return buscarRecursivo(atual.direita, nivel);
    }

    public void remover(int nivel) {
        if (buscar(nivel) == null) {
            System.out.println("Nenhum personagem encontrado com esse nivel.");
        } else {
            raiz = removerRecursivo(raiz, nivel);
            System.out.println("Personagem removido com sucesso.");
        }
    }

    private No removerRecursivo(No atual, int nivel) {
        if (atual == null) {
            return null;
        }

        if (nivel < atual.personagem.getNivel()) {
            atual.esquerda = removerRecursivo(atual.esquerda, nivel);
        } else if (nivel > atual.personagem.getNivel()) {
            atual.direita = removerRecursivo(atual.direita, nivel);
        } else {
            if (atual.esquerda == null && atual.direita == null) {
                return null;
            }

            if (atual.esquerda == null) {
                return atual.direita;
            }

            if (atual.direita == null) {
                return atual.esquerda;
            }

            No menor = encontrarMenor(atual.direita);
            atual.personagem = menor.personagem;
            atual.direita = removerRecursivo(atual.direita, menor.personagem.getNivel());
        }

        return atual;
    }

    private No encontrarMenor(No atual) {
        if (atual.esquerda == null) {
            return atual;
        }

        return encontrarMenor(atual.esquerda);
    }

    public void exibirEmOrdem() {
        if (estaVazia()) {
            System.out.println("Nenhum personagem cadastrado.");
        } else {
            exibirEmOrdemRecursivo(raiz);
        }
    }

    private void exibirEmOrdemRecursivo(No atual) {
        if (atual != null) {
            exibirEmOrdemRecursivo(atual.esquerda);
            System.out.println(atual.personagem);
            System.out.println("------------------------------");
            exibirEmOrdemRecursivo(atual.direita);
        }
    }

    public void exibirPreOrdem() {
        if (estaVazia()) {
            System.out.println("Nenhum personagem cadastrado.");
        } else {
            exibirPreOrdemRecursivo(raiz);
        }
    }

    private void exibirPreOrdemRecursivo(No atual) {
        if (atual != null) {
            System.out.println(atual.personagem);
            System.out.println("------------------------------");
            exibirPreOrdemRecursivo(atual.esquerda);
            exibirPreOrdemRecursivo(atual.direita);
        }
    }

    public void exibirPosOrdem() {
        if (estaVazia()) {
            System.out.println("Nenhum personagem cadastrado.");
        } else {
            exibirPosOrdemRecursivo(raiz);
        }
    }

    private void exibirPosOrdemRecursivo(No atual) {
        if (atual != null) {
            exibirPosOrdemRecursivo(atual.esquerda);
            exibirPosOrdemRecursivo(atual.direita);
            System.out.println(atual.personagem);
            System.out.println("------------------------------");
        }
    }

    public int contarPersonagens() {
        return contarRecursivo(raiz);
    }

    private int contarRecursivo(No atual) {
        if (atual == null) {
            return 0;
        }

        return 1 + contarRecursivo(atual.esquerda) + contarRecursivo(atual.direita);
    }

    public int calcularAltura() {
        return alturaRecursiva(raiz);
    }

    private int alturaRecursiva(No atual) {
        if (atual == null) {
            return 0;
        }

        int alturaEsquerda = alturaRecursiva(atual.esquerda);
        int alturaDireita = alturaRecursiva(atual.direita);

        if (alturaEsquerda > alturaDireita) {
            return alturaEsquerda + 1;
        }

        return alturaDireita + 1;
    }

    public void exibirMaisForte() {
        if (estaVazia()) {
            System.out.println("Nenhum personagem cadastrado.");
            return;
        }

        No atual = raiz;

        while (atual.direita != null) {
            atual = atual.direita;
        }

        System.out.println("Personagem mais forte:");
        System.out.println(atual.personagem);
    }

    public void exibirMaisFraco() {
        if (estaVazia()) {
            System.out.println("Nenhum personagem cadastrado.");
            return;
        }

        No atual = raiz;

        while (atual.esquerda != null) {
            atual = atual.esquerda;
        }

        System.out.println("Personagem mais fraco:");
        System.out.println(atual.personagem);
    }
}
