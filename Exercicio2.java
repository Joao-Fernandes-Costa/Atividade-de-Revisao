import java.util.EmptyStackException;
import java.util.Scanner;
class Operacao {
    String conteudo;
    public Operacao(String conteudo) { this.conteudo = conteudo; }
}
class Pilha {
    private java.util.List<Operacao> elementos = new java.util.ArrayList<>();
    public void push(Operacao op) { elementos.add(op); }
    public Operacao pop() {
        if (is_empty()) throw new EmptyStackException();
        return elementos.remove(elementos.size() - 1);
    }
    public boolean is_empty() { return elementos.isEmpty(); }
}

public class Exercicio2 {
    private String textoAtual = "";
    private Pilha pilhaDesfazer = new Pilha();
    private Pilha pilhaRefazer = new Pilha();
    private void salvarParaDesfazer() {
        pilhaDesfazer.push(new Operacao(textoAtual));
        while (!pilhaRefazer.is_empty()) { pilhaRefazer.pop(); }
    }
    public void executar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Editor de Texto (Comandos: INSERIR <t>, REMOVER <n>, DESFAZER, REFAZER, IMPRIMIR, SAIR) ---");
        while (true) {
            System.out.print("> ");
            String entrada = scanner.nextLine().trim();
            if (entrada.equalsIgnoreCase("SAIR")) break;
            String[] partes = entrada.split(" ", 2);
            String comando = partes[0].toUpperCase();
            try {
                switch (comando) {
                    case "INSERIR":
                        if (partes.length < 2) { System.out.println("Erro: Digite o texto."); break; }
                        salvarParaDesfazer();
                        textoAtual += partes[1];
                        break;
                    case "REMOVER":
                        if (partes.length < 2) { System.out.println("Erro: Digite a quantidade."); break; }
                        salvarParaDesfazer();
                        int n = Integer.parseInt(partes[1]);
                        textoAtual = textoAtual.substring(0, Math.max(0, textoAtual.length() - n));
                        break;
                    case "DESFAZER":
                        if (!pilhaDesfazer.is_empty()) {
                            pilhaRefazer.push(new Operacao(textoAtual));
                            textoAtual = pilhaDesfazer.pop().conteudo;
                        } else { System.out.println("Nada para desfazer."); }
                        break;
                    case "REFAZER":
                        if (!pilhaRefazer.is_empty()) {
                            pilhaDesfazer.push(new Operacao(textoAtual));
                            textoAtual = pilhaRefazer.pop().conteudo;
                        } else { System.out.println("Nada para refazer."); }
                        break;
                    case "IMPRIMIR":
                        System.out.println(">> " + textoAtual);
                        break;
                    default:
                        System.out.println("Comando desconhecido.");
                }
            } catch (Exception e) {
                System.out.println("Erro ao processar comando: " + e.getMessage());
            }
        }
        scanner.close();
    }
    public static void main(String[] args) {
        new Exercicio2().executar();
    }
}