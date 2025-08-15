package simulado;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CadastroAp {
    public static void main(String[] args) {

        Musica m1 = new Musica();
        m1.id =  22;
        m1.titulo = "Vai Me Dando corda";
        m1.artista = "Grupo Menos é Mais";
        m1.duracaoSeg = 240;
        m1.genero = "Pagode";
        
        Musica m2 = new Musica(25, "Saturno", "BIN", 307, "Hip-Hop/Rap");
        
        Musica m3 = new Musica(28, "Vem Cá", "Pelé MilFlows", 247, "Hip-Hop/Rap");
        
        
        List<Musica> musicas = new ArrayList<>();
        musicas.add(m1);
        musicas.add(m2);
        musicas.add(m3);
        
        Playlist playlist = new Playlist();
        playlist.id = 222;
        playlist.nome = "MAIS OUVIDAS";
        playlist.publica = true;
        playlist.totalMusicas = 3; 
        playlist.duracaoTotalSeg = 794;
        playlist.dataCriacao = LocalDateTime.now();
        playlist.musicas = musicas;

        System.out.println("\t   PLAYLIST  ");
        System.out.println("\nID: " + playlist.id);
        System.out.println("PÚBLICA: " + playlist.publica);
        System.out.println("TOTAL DE MÚSICAS: " + playlist.totalMusicas);
        System.out.println("DURAÇÃO: " + playlist.duracaoTotalSeg);
        System.out.println("DATA DE CRIAÇÃO: "  + playlist.dataCriacao);

        for(Musica musica : playlist.musicas){
        System.out.println("\nID: " + musica.id);
        System.out.println("TÍTULO : " + musica.titulo);
        System.out.println("ARTISTA: " + musica.artista);
        System.out.println("DURAÇÃO: " + musica.duracaoSeg);
        System.out.println("GÊNERO: " + musica.genero);
        }
    }
    }

