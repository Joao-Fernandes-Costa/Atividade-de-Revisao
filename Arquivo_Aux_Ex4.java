class Musica {
    String titulo;
    String artista;
    Musica proximo;
    public Musica(String titulo, String artista) {
        this.titulo = titulo;
        this.artista = artista;
        this.proximo = null;
    }
    @Override
    public String toString() {
        return "Título: " + titulo + " | Artista: " + artista;
    }
}

class Playlist {
    private Musica inicio;
    public void adicionarMusica(String titulo, String artista) {
        Musica novaMusica = new Musica(titulo, artista);
        if (inicio == null) {
            inicio = novaMusica;
        } else {
            Musica auxiliar = inicio;
            while (auxiliar.proximo != null) {
                auxiliar = auxiliar.proximo;
            }
            auxiliar.proximo = novaMusica;
        }
        System.out.println("Música adicionada!");
    }
    public boolean removerMusica(String titulo) {
        if (inicio == null) return false;
        if (inicio.titulo.equalsIgnoreCase(titulo)) {
            inicio = inicio.proximo;
            return true;
        }
        Musica atual = inicio;
        Musica anterior = null;
        while (atual != null && !atual.titulo.equalsIgnoreCase(titulo)) {
            anterior = atual;
            atual = atual.proximo;
        }
        if (atual != null) {
            anterior.proximo = atual.proximo;
            return true;
        }
        return false;
    }
    public void buscarMusica(String titulo) {
        Musica auxiliar = inicio;
        while (auxiliar != null) {
            if (auxiliar.titulo.equalsIgnoreCase(titulo)) {
                System.out.println("Encontrada! Artista: " + auxiliar.artista);
                return;
            }
            auxiliar = auxiliar.proximo;
        }
        System.out.println("Música não encontrada.");
    }
    public void listarMusicas() {
        if (inicio == null) {
            System.out.println("A playlist está vazia.");
            return;
        }
        System.out.println("\n--- Minha Playlist ---");
        Musica auxiliar = inicio;
        while (auxiliar != null) {
            System.out.println(auxiliar);
            auxiliar = auxiliar.proximo;
        }
    }
}