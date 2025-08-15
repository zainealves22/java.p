package simulado;

import java.time.LocalDateTime;
import java.util.List;

public class Playlist {
    int id;
    String nome;
    boolean publica;
    int totalMusicas;
    int duracaoTotalSeg;
    LocalDateTime dataCriacao;
    List<Musica> musicas; 
}
