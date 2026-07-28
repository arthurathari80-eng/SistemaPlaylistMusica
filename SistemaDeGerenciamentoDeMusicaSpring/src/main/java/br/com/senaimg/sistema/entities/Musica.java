package br.com.senaimg.sistema.entities;

public class Musica {
    private String titulo;
    private String artista;

    public Musica(){

    }

    public Musica(String titulo, String artista) {
        this.titulo = titulo;
        this.artista = artista;
    }

    public String getTitulo() {
        return titulo.trim();
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista.trim();
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }



    public String toString() {
        return ("Título: " + titulo + "| Artista: " + artista);
    }
}
