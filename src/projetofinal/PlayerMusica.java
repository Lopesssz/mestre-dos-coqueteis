package projetofinal;


import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;

//Classe para introduir a musica 
public class PlayerMusica {
    private Clip clip;

    public PlayerMusica(String caminhoArquivo) {
        try {
            URL url = getClass().getResource(caminhoArquivo);
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(url);
            clip = AudioSystem.getClip();
            clip.open(audioIn);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public void tocarLoop() {
        if (clip != null) {
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();
        }
    }

    public void parar() {
        if (clip != null) {
            clip.stop();
            clip.close();
        }
    }
}