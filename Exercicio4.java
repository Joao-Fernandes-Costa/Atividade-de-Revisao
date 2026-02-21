import java.util.Scanner;
public class Exercicio4 {
    public static void main(String[] args) {
        Playlist minhaLista = new Playlist();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n1. Adicionar Música");
            System.out.println("2. Remover Música");
            System.out.println("3. Buscar Música");
            System.out.println("4. Listar Músicas");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {
                case 1:
                    System.out.print("Título: ");
                    String t = scanner.nextLine();
                    System.out.print("Artista: ");
                    String a = scanner.nextLine();
                    minhaLista.adicionarMusica(t, a);
                    break;
                case 2:
                    System.out.print("Título para remover: ");
                    String tituloRemover = scanner.nextLine();
                    if (minhaLista.removerMusica(tituloRemover)) {
                        System.out.println("🗑️ Música removida.");
                    } else {
                        System.out.println("⚠️ Música não encontrada.");
                    }
                    break;
                case 3:
                    System.out.print("Título para buscar: ");
                    String tituloBusca = scanner.nextLine();
                    minhaLista.buscarMusica(tituloBusca);
                    break;
                case 4:
                    minhaLista.listarMusicas();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}