import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Exercicio1 {

        int id_aluno;
        String nome_arquivo;
        int numero_Paginas;
        Scanner scanner = new Scanner(System.in);
        Queue<String> trabalhos = new LinkedList<>();
        
        public void  ProcessarTrabalho(){
            if (trabalhos.isEmpty()) {
                System.out.println("Não há trabalhos para processar.");
            } else {
                String trabalho = trabalhos.poll();
                System.out.println("Processando trabalho: " + trabalho);
            }
        }
        public void AdicionarTrabalho(){
        System.out.println("Digite o numero de Id do aluno:");
        id_aluno = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Digite o nome do arquivo:");
        nome_arquivo = scanner.nextLine();
        System.out.println("Digite o numero de paginas:");
        numero_Paginas = scanner.nextInt();
        trabalhos.offer(id_aluno + " " + nome_arquivo + " " + numero_Paginas);
        System.out.println("Trabalho adicionado à fila: " + trabalhos.peek());
        }
public void Iniciar(){
    while (true) {
        System.out.println("Selecione uma opção:");
        System.out.println("1 - Adicionar trabalho à fila");
        System.out.println("2 - Processar próximo trabalho");
        System.out.println("3 - Verifica se a fila esta vazia");
        System.out.println("4 - Sair");
        int opcao = scanner.nextInt();
        switch (opcao) {
            case 1:
                AdicionarTrabalho();
                break;
            case 2:
                ProcessarTrabalho();
                break;
            case 3:
                if (trabalhos.isEmpty()) {
                    System.out.println("A fila de trabalhos está vazia.");
                } else {
                    System.out.println("A fila de trabalhos não está vazia.");
                }
                break;
            case 4:
                System.out.println("Saindo do programa.");
                return;
            default:
                System.out.println("Opção inválida. Tente novamente.");
        }
    }
}
public static void main(String[] args) {
        new Exercicio1().Iniciar();
    }
    }
