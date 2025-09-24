package projetofinal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

//Classe para poder arrastar os ingredientes
class PainelIngredientesArrastaveis extends JPanel {

    private final List<ImagemArrastavel> imagensArrastaveis = new ArrayList<>();
    private ImagemArrastavel imagemSendoArrastada = null; // The image currently being dragged
    private Point pontoAncoragem; // Offset from the image's top-left corner to the mouse click point
    private final Rectangle dropZone;
    private final JanelaPrincipal janelaPrincipal;

    public PainelIngredientesArrastaveis(List<Ingrediente> ingredientes, JanelaPrincipal janela) {
        this.janelaPrincipal = janela;
        setOpaque(false);

        
        this.dropZone = new Rectangle(260, 630, 120, 100);

        // Adicionando os ingredientes
        for (int i = 0; i < ingredientes.size(); i++) {
            Ingrediente ing = ingredientes.get(i);
            ImageIcon icon = null;

            //Adicionando imagem 
            if (i == 0) { 
                icon = new ImageIcon(getClass().getResource("/recursos/vodka.png"));
            } else if (i == 1) { 
                icon = new ImageIcon(getClass().getResource("/recursos/cachaça.png"));
            } else if (i == 2) { 
                icon = new ImageIcon(getClass().getResource("/recursos/laranja.png"));
            } else if (i == 3) { 
                icon = new ImageIcon(getClass().getResource("/recursos/leite.png"));
            } else if (i == 4) { 
                icon = new ImageIcon(getClass().getResource("/recursos/licor.png"));
            } else if (i == 5) { 
                icon = new ImageIcon(getClass().getResource("/recursos/limao.png"));
            }

            if (icon != null && icon.getImageLoadStatus() == MediaTracker.COMPLETE) {
                Image image = icon.getImage().getScaledInstance(160, 160, Image.SCALE_SMOOTH);
                // Posição dos ingredientes na tela
                Point[] positions = {
                	    // First group
                	    new Point(0, 730), 
                	    new Point(350, 730), 
                	    new Point(500, 730), 
                	    
                	    new Point(650, 740),
                	    new Point(800, 730), 
                	    new Point(950, 770)  
                	};
                Point initialPosition = positions[i];
                imagensArrastaveis.add(new ImagemArrastavel(ing, image, initialPosition));
            } else {
                System.err.println("Could not load image for ingredient: " + ing.getNome());
            }
        }

        MouseAdapter mouseAdapter = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // Find which image was clicked on (iterate backwards to prioritize top layers)
                for (int i = imagensArrastaveis.size() - 1; i >= 0; i--) {
                    ImagemArrastavel img = imagensArrastaveis.get(i);
                    if (img.getBounds().contains(e.getPoint())) {
                        imagemSendoArrastada = img;
                        pontoAncoragem = new Point(e.getX() - img.getCurrentPosition().x, e.getY() - img.getCurrentPosition().y);
                        // Move the dragged image to the end of the list so it's drawn on top
                        imagensArrastaveis.remove(img);
                        imagensArrastaveis.add(img);
                        repaint();
                        break;
                    }
                }
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (imagemSendoArrastada != null) {
                    // Update the image's position based on the mouse drag
                    int newX = e.getX() - pontoAncoragem.x;
                    int newY = e.getY() - pontoAncoragem.y;
                    imagemSendoArrastada.getCurrentPosition().setLocation(newX, newY);
                    repaint();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (imagemSendoArrastada != null) {
                    // Check if the image was dropped in the target zone
                    if (imagemSendoArrastada.getBounds().intersects(dropZone)) {
                        janelaPrincipal.adicionarIngrediente(imagemSendoArrastada.getIngrediente());
                    }
                    // Snap the image back to its original starting position
                    imagemSendoArrastada.resetPosition();
                    imagemSendoArrastada = null; // We are no longer dragging anything
                    repaint();
                }
            }
        };

        addMouseListener(mouseAdapter);
        addMouseMotionListener(mouseAdapter);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        

        // Draw all the ingredient images
        for (ImagemArrastavel img : imagensArrastaveis) {
            img.draw(g);
        }
       
    }

    
    private static class ImagemArrastavel {
        private final Ingrediente ingrediente;
        private final Image image;
        private final Point initialPosition;
        private final Point currentPosition;

        public ImagemArrastavel(Ingrediente ingrediente, Image image, Point initialPosition) {
            this.ingrediente = ingrediente;
            this.image = image;
            this.initialPosition = initialPosition;
            this.currentPosition = new Point(initialPosition);
        }

        public Ingrediente getIngrediente() { return ingrediente; }
        public Point getCurrentPosition() { return currentPosition; }
        public Rectangle getBounds() {
            return new Rectangle(currentPosition.x, currentPosition.y, image.getWidth(null), image.getHeight(null));
        }

        public void resetPosition() {
            currentPosition.setLocation(initialPosition);
        }

        public void draw(Graphics g) {
            g.drawImage(image, currentPosition.x, currentPosition.y, null);
        }
    }
}