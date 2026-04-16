
package br.ulbra.atv7;



    import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TestePerfume {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> perfumes = new ArrayList<>();
        int opcao = 0;

        do {
            System.out.println("\n--- MENU PERFUMES ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Alterar");
            System.out.println("3 - Excluir");
            System.out.println("4 - Listar");
            System.out.println("5 - Quantidade");
            System.out.println("6 - Limpar lista");
            System.out.println("7 - Pesquisar");
            System.out.println("8 - Ordenar");
            System.out.println("9 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o nome do perfume: ");
                    String nome = sc.nextLine();
                    perfumes.add(nome);
                    System.out.println("Perfume cadastrado.");
                    break;

                case 2:
                    System.out.print("Digite o nome do perfume para alterar: ");
                    String antigo = sc.nextLine();

                    if (perfumes.contains(antigo)) {
                        System.out.print("Novo nome: ");
                        String novo = sc.nextLine();
                        int pos = perfumes.indexOf(antigo);
                        perfumes.set(pos, novo);
                        System.out.println("Alterado com sucesso.");
                    } else {
                        System.out.println("Perfume não encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Digite o perfume para excluir: ");
                    String remover = sc.nextLine();

                    if (perfumes.contains(remover)) {
                        System.out.print("Tem certeza? (S/N): ");
                        String conf = sc.nextLine();

                        if (conf.equalsIgnoreCase("S")) {
                            perfumes.remove(remover);
                            System.out.println("Removido.");
                        } else {
                            System.out.println("Cancelado.");
                        }
                    } else {
                        System.out.println("Perfume não encontrado.");
                    }
                    break;

                case 4:
                    if (perfumes.isEmpty()) {
                        System.out.println("Lista vazia.");
                    } else {
                        for (String p : perfumes) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Total: " + perfumes.size());
                    break;

                case 6:
                    System.out.print("Tem certeza que deseja limpar? (S/N): ");
                    String conf2 = sc.nextLine();

                    if (conf2.equalsIgnoreCase("S")) {
                        perfumes.clear();
                        System.out.println("Lista limpa.");
                    } else {
                        System.out.println("Cancelado.");
                    }
                    break;

                case 7:
                    System.out.print("Digite o nome para pesquisar: ");
                    String busca = sc.nextLine();

                    if (perfumes.contains(busca)) {
                        System.out.println("Perfume encontrado.");
                    } else {
                        System.out.println("Não encontrado.");
                    }
                    break;

                case 8:
                    ArrayList<String> copia = new ArrayList<>(perfumes);

                    Collections.sort(perfumes);

                    System.out.println("Lista ordenada:");
                    for (String p : perfumes) {
                        System.out.println(p);
                    }

                    System.out.println("\nLista original:");
                    for (String p : copia) {
                        System.out.println(p);
                    }
                    break;

                case 9:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 9);

        sc.close();
    }
}

