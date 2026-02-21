public class Exercicio3 {
    static final char PAREDE = '#';
    static final char CAMINHO = '.';
    static final char ENTRADA = 'E';
    static final char SAIDA = 'S';
    static final char PASSAGEM = '*';
    public static void main(String[] args) {
        char[][] labirinto = {
            {'#', '#', '#', '#', '#'},
            {'#', 'E', '.', '.', '#'},
            {'#', '#', '#', '.', '#'},
            {'#', '.', '.', 'S', '#'},
            {'#', '#', '#', '#', '#'}
        };
        int linhaE = 1, colE = 1;
        System.out.println("Labirinto Inicial:");
        imprimirLabirinto(labirinto);
        if (resolverLabirinto(labirinto, linhaE, colE)) {
            System.out.println("\nCaminho Encontrado:");
            imprimirLabirinto(labirinto);
        } else {
            System.out.println("\nLabirinto sem saída.");
        }
    }
    public static boolean resolverLabirinto(char[][] lab, int r, int c) {
        if (r < 0 || r >= lab.length || c < 0 || c >= lab[0].length || lab[r][c] == PAREDE) {
            return false;
        }
        if (lab[r][c] == SAIDA) {
            return true;
        }
        if (lab[r][c] == PASSAGEM || (lab[r][c] != CAMINHO && lab[r][c] != ENTRADA)) {
            return false;
        }
        char original = lab[r][c];
        if (lab[r][c] != ENTRADA) lab[r][c] = PASSAGEM;
        if (resolverLabirinto(lab, r + 1, c) ||
            resolverLabirinto(lab, r - 1, c) ||
            resolverLabirinto(lab, r, c + 1) ||
            resolverLabirinto(lab, r, c - 1)) {
            return true;
        }
        if (lab[r][c] != ENTRADA) lab[r][c] = original;
        return false;
    }
    public static void imprimirLabirinto(char[][] lab) {
        for (char[] linha : lab) {
            for (char celula : linha) {
                System.out.print(celula);
            }
            System.out.println();
        }
    }
}