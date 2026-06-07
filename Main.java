import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ArvorePersonagens arvore = new ArvorePersonagens();
        int opcao;

        do {
            mostrarMenu();
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    inserirPersonagem(arvore);
                    break;
                case 2:
                    buscarPersonagem(arvore);
                    break;
                case 3:
                    removerPersonagem(arvore);
                    break;
                case 4:
                    arvore.exibirEmOrdem();
                    break;
                case 5:
                    arvore.exibirMaisForte();
                    break;
                case 6:
                    arvore.exibirMaisFraco();
                    break;
                case 7:
                    System.out.println("Quantidade de personagens: " + arvore.contarPersonagens());
                    break;
                case 8:
                    System.out.println("Altura da arvore: " + arvore.calcularAltura());
                    break;
                case 9:
                    arvore.exibirPreOrdem();
                    break;
                case 10:
                    arvore.exibirPosOrdem();
                    break;
                case 11:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 11);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("===== ARQUIVO DE PERSONAGENS DE PEDWAR =====");
        System.out.println();
        System.out.println("1. Inserir personagem");
        System.out.println("2. Buscar personagem pelo nivel");
        System.out.println("3. Remover personagem");
        System.out.println("4. Exibir personagens em ordem crescente de nivel");
        System.out.println("5. Exibir personagem mais forte");
        System.out.println("6. Exibir personagem mais fraco");
        System.out.println("7. Mostrar quantidade de personagens");
        System.out.println("8. Mostrar altura da arvore");
        System.out.println("9. Exibir personagens em pre-ordem");
        System.out.println("10. Exibir personagens em pos-ordem");
        System.out.println("11. Encerrar sistema");
        System.out.println();
    }

    private static void inserirPersonagem(ArvorePersonagens arvore) {
        System.out.println();
        System.out.println("Cadastro de personagem");

        String nome = lerTexto("Nome: ");
        String classePersonagem = lerTexto("Classe: ");
        int nivel = lerInteiroPositivo("Nivel: ");
        int pontosDeVida = lerInteiroPositivo("Pontos de vida: ");
        String tipoArma = lerTexto("Tipo de arma: ");

        Personagem personagem = new Personagem(nome, classePersonagem, nivel, pontosDeVida, tipoArma);
        arvore.inserir(personagem);
    }

    private static void buscarPersonagem(ArvorePersonagens arvore) {
        int nivel = lerInteiroPositivo("Digite o nivel do personagem: ");
        Personagem personagem = arvore.buscar(nivel);

        if (personagem == null) {
            System.out.println("Nenhum personagem encontrado com esse nivel.");
        } else {
            System.out.println("Personagem encontrado:");
            System.out.println(personagem);
        }
    }

    private static void removerPersonagem(ArvorePersonagens arvore) {
        int nivel = lerInteiroPositivo("Digite o nivel do personagem que deseja remover: ");
        arvore.remover(nivel);
    }

    private static String lerTexto(String mensagem) {
        String texto;

        do {
            System.out.print(mensagem);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Esse campo nao pode ficar vazio.");
            }
        } while (texto.isEmpty());

        return texto;
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine();

            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero valido.");
            }
        }
    }

    private static int lerInteiroPositivo(String mensagem) {
        int numero;

        do {
            numero = lerInteiro(mensagem);

            if (numero <= 0) {
                System.out.println("Digite um numero maior que zero.");
            }
        } while (numero <= 0);

        return numero;
    }
}
