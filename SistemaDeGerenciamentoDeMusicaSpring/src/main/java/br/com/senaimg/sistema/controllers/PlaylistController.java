package br.com.senaimg.sistema.controllers;

import br.com.senaimg.sistema.entities.Musica;
import org.springframework.web.bind.annotation.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/playlist")
public class PlaylistController {
    @GetMapping("/listar")
    public List<Musica> listar() {

        List<Musica> playlist = new ArrayList<>();

        String path = "C:\\playlist\\minha_playlist.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] split = line.split("\\|");

                if (split.length >= 2) {
                    String titulo = split[0].replace("Título: ", "");
                    String artista = split[1].replace("Artista: ", "").trim();

                    Musica musica = new Musica(titulo,artista);

                    playlist.add(musica);

                    System.out.println();
                }
            }
        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());

            e.printStackTrace();
        }
        return playlist;
    }

    @PostMapping("/adicionar")
    public String adicionar(@RequestBody Musica novaMusica) {

         String path = "C:\\playlist\\minha_playlist.txt";

        try (FileWriter fw = new FileWriter(path, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            String linha = "Título: " + novaMusica.getTitulo() + " | Artista: " + novaMusica.getArtista();

            bw.write(linha);
            bw.newLine();

            return "Música salva com sucesso!";

        } catch (IOException e) {
            e.printStackTrace();
            return "Erro ao salvar a música: " + e.getMessage();
        }
    }
}
