import java.util.Scanner;

public class controle_estoque {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] produtos = new String[100];
        int[] estoque = new int[100];

        int totalProdutos = 0;
        int opcao = 0;

        while (opcao != 5) {

            System.out.println("\n===== CONTROLE DE ESTOQUE =====");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Atualizar estoque");
            System.out.println("4 - Ver estoque baixo");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {

                System.out.print("Nome do produto: ");
                produtos[totalProdutos] = scanner.nextLine();

                System.out.print("Quantidade em estoque: ");
                estoque[totalProdutos] = scanner.nextInt();
                scanner.nextLine();

                totalProdutos++;

                System.out.println("Produto cadastrado com sucesso!");

            } else if (opcao == 2) {

                System.out.println("\n===== LISTA DE PRODUTOS =====");

                if (totalProdutos == 0) {
                    System.out.println("Nenhum produto cadastrado.");
                } else {

                    for (int i = 0; i < totalProdutos; i++) {

                        System.out.println(
                                (i + 1) + " - " +
                                produtos[i] +
                                " | Estoque: " +
                                estoque[i]
                        );
                    }
                }

            } else if (opcao == 3) {

                if (totalProdutos == 0) {

                    System.out.println("Nenhum produto cadastrado.");

                } else {

                    System.out.println("\n===== ATUALIZAR ESTOQUE =====");

                    for (int i = 0; i < totalProdutos; i++) {

                        System.out.println(
                                (i + 1) + " - " +
                                produtos[i] +
                                " | Estoque atual: " +
                                estoque[i]
                        );
                    }

                    System.out.print("Escolha o número do produto: ");
                    int indice = scanner.nextInt() - 1;

                    if (indice >= 0 && indice < totalProdutos) {

                        System.out.println("1 - Adicionar estoque");
                        System.out.println("2 - Remover estoque");

                        int tipo = scanner.nextInt();

                        System.out.print("Quantidade: ");
                        int quantidade = scanner.nextInt();

                        if (tipo == 1) {

                            estoque[indice] += quantidade;

                            System.out.println("Estoque atualizado!");

                        } else if (tipo == 2) {

                            if (quantidade <= estoque[indice]) {

                                estoque[indice] -= quantidade;

                                System.out.println("Estoque atualizado!");

                            } else {

                                System.out.println("Quantidade maior que o estoque disponível.");
                            }

                        } else {

                            System.out.println("Opção inválida.");
                        }

                    } else {

                        System.out.println("Produto inválido.");
                    }
                }

            } else if (opcao == 4) {

                System.out.println("\n===== ESTOQUE BAIXO =====");

                boolean encontrou = false;

                for (int i = 0; i < totalProdutos; i++) {

                    if (estoque[i] <= 5) {

                        System.out.println(
                                produtos[i] +
                                " | Estoque: " +
                                estoque[i]
                        );

                        encontrou = true;
                    }
                }

                if (!encontrou) {

                    System.out.println("Nenhum produto com estoque baixo.");
                }

            } else if (opcao == 5) {

                System.out.println("Sistema encerrado.");

            } else {

                System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}