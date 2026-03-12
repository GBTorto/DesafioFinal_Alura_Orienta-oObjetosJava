package br.com.gbtorto.musicas.modelos;

public class Podcast extends Audio{
    private String donoPodcast;
    private String descricao;

    public String getDonoPodcast() {
        return donoPodcast;
    }

    public void setDonoPodcast(String donoPodcast) {
        this.donoPodcast = donoPodcast;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public int getClassificacao() {
        if (this.getTotalCurtidas() > 500){
            return 10;
        } else {
            return 5;
        }
    }
}
