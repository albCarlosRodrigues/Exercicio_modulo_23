import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Produto[] produtos = {
                new Televisao(),
                new Radio(),
                new Videogame(),
                new Tablet(),
                new Celular()
        };

        Produto[] compras = new Produto[10];
        int quantidadeCompras = 0;

        System.out.println("================================");
        System.out.println("       BEM-VINDO À LOJA");
        System.out.println("================================");

        boolean continuar = true;

        while (continuar) {

            System.out.println();
            System.out.println("Produtos disponíveis:");

            for (int i = 0; i < produtos.length; i++) {
                System.out.println(
                        (i + 1) + " - " +
                                produtos[i].getNome() +
                                " - R$ " +
                                String.format("%.2f", produtos[i].getPreco())
                );
            }

            System.out.println("0 - Finalizar compra");

            System.out.print("\nEscolha um produto: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida. Digite apenas números.");
                scanner.nextLine();
                continue;
            }

            int opcao = scanner.nextInt();

            if (opcao == 0) {
                continuar = false;
                continue;
            }

            if (opcao < 1 || opcao > produtos.length) {
                System.out.println("Produto inexistente.");
                continue;
            }

            System.out.print("Quantidade desejada: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Quantidade inválida.");
                scanner.nextLine();
                continue;
            }

            int quantidade = scanner.nextInt();

            if (quantidade <= 0) {
                System.out.println("A quantidade deve ser maior que zero.");
                continue;
            }

            Produto produtoEscolhido = produtos[opcao - 1];

            for (int i = 0; i < quantidade; i++) {

                if (quantidadeCompras == compras.length) {
                    compras = Arrays.copyOf(
                            compras,
                            compras.length * 2
                    );
                }

                compras[quantidadeCompras] = produtoEscolhido;
                quantidadeCompras++;
            }

            System.out.println(
                    quantidade + " unidade(s) de " +
                            produtoEscolhido.getNome() +
                            " adicionada(s) à compra."
            );
        }

        System.out.println();
        System.out.println("================================");
        System.out.println("         RESUMO DA COMPRA");
        System.out.println("================================");

        if (quantidadeCompras == 0) {

            System.out.println("Nenhum produto foi comprado.");

        } else {

            double precoFinal = 0;

            for (Produto produto : produtos) {

                int quantidade = 0;

                for (int i = 0; i < quantidadeCompras; i++) {

                    if (compras[i].getNome().equals(produto.getNome())) {
                        quantidade++;
                    }
                }

                if (quantidade > 0) {

                    double subtotal = quantidade * produto.getPreco();

                    precoFinal += subtotal;

                    System.out.println();
                    System.out.println("Produto: " + produto.getNome());
                    System.out.println("Quantidade: " + quantidade);
                    System.out.println(
                            "Preço unitário: R$ " +
                                    String.format("%.2f", produto.getPreco())
                    );
                    System.out.println(
                            "Subtotal: R$ " +
                                    String.format("%.2f", subtotal)
                    );
                }
            }

            System.out.println();
            System.out.println("--------------------------------");
            System.out.println(
                    "PREÇO FINAL: R$ " +
                            String.format("%.2f", precoFinal)
            );
        }

        System.out.println("================================");
        System.out.println("Obrigado pela compra!");

        scanner.close();
    }
}