package br.com.gbtorto.musicas.principal;

import br.com.gbtorto.musicas.modelos.MinhasPreferidas;
import br.com.gbtorto.musicas.modelos.Musicas;
import br.com.gbtorto.musicas.modelos.Podcast;

public class Main {
    static void main(String[] args) {
        Musicas rapAkatsuki = new Musicas();
        rapAkatsuki.setTitulo("Akatsuki");
        rapAkatsuki.setArtista("7minutoz");
        rapAkatsuki.setGenero("Rap geek");

        for (int i = 0; i < 500; i++){
            rapAkatsuki.reproduz();
        }

        for (int i = 0; i < 50; i++){
            rapAkatsuki.curte();
        }

        Podcast flowPodcast = new Podcast();
        flowPodcast.setTitulo("FABIO GIGA + BITELO + XUCRÃO");
        flowPodcast.setDonoPodcast("Igão");
        flowPodcast.setDescricao("Um podcast para amantes de fisiculturismo e strongmans");

        for (int i = 0; i < 500; i++){
            flowPodcast.reproduz();
        }

        for (int i = 0; i < 50; i++){
            flowPodcast.curte();
        }

        MinhasPreferidas minhasPreferidas = new MinhasPreferidas();
        minhasPreferidas.inclui(rapAkatsuki);
        minhasPreferidas.inclui(flowPodcast);
    }
}
