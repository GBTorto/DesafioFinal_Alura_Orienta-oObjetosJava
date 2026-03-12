package br.com.gbtorto.musicas.modelos;

public class MinhasPreferidas {
    public void inclui(Audio audio){
        if (audio.getClassificacao() >= 9){
            System.out.println(audio.getTitulo() + " é considerado um baita sucesso!");
        } else {
            System.out.println(audio.getTitulo() + " não é aclamado pelo público.");
        }
    }
}
