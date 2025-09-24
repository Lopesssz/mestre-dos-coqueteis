package projetofinal;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

//Classe para adicionar as Imagens
public class PainelComFundo extends JPanel {

    private static final long serialVersionUID = 1L;
    private Image imagemFundo;

    public PainelComFundo(String caminhoDaImagem) {
        URL url = getClass().getResource(caminhoDaImagem);
        if (url != null) {
            imagemFundo = new ImageIcon(url).getImage();
        } else {
            System.err.println("Recurso não encontrado: " + caminhoDaImagem);
        }
    }
    
    public void setImagemFundo(String caminhoDaImagem) {
        URL url = getClass().getResource(caminhoDaImagem);
        if (url != null) {
            this.imagemFundo = new ImageIcon(url).getImage();
        } else {
            
            System.err.println("Recurso não encontrado: " + caminhoDaImagem);
        }
        repaint(); // ESSENCIAL: Solicita que o painel seja redesenhado para exibir a nova imagem.
    }
    
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (imagemFundo == null) return; 

        int painelLargura = getWidth();
        int painelAltura = getHeight();

        int imagemLargura = imagemFundo.getWidth(this);
        int imagemAltura = imagemFundo.getHeight(this);

        
        if (imagemLargura <= 0 || imagemAltura <= 0) return;

        
        double escala = Math.max((double)painelLargura / imagemLargura, (double)painelAltura / imagemAltura);

        
        int novaLargura = (int)(imagemLargura * escala);
        int novaAltura = (int)(imagemAltura * escala);

        
        int x = (painelLargura - novaLargura) / 2;
        int y = (painelAltura - novaAltura) / 2;

        
        g.drawImage(imagemFundo, x, y, novaLargura, novaAltura, this);
    }
}