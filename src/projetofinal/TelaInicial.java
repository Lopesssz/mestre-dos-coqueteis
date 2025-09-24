package projetofinal;

import javax.swing.*;
import java.awt.*;

public class TelaInicial extends JFrame {
	
    public TelaInicial() {
        setTitle("Mestre dos Coquetéis");
        setSize(1536, 1024);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        //Play na musica
        PlayerMusica playerMusica = new PlayerMusica("/recursos/inicio.wav");
        playerMusica.tocarLoop();
        
        //Imagem da tela
        PainelComFundo painelFundo = new PainelComFundo("/recursos/barimg.jpg");
        painelFundo.setLayout(new BorderLayout(20, 20));
        painelFundo.setBorder(BorderFactory.createEmptyBorder(80, 50, 50, 50));

        //Mensagem de baixo do titulo 
        JLabel mensagem = new JLabel("<html><div style='text-align: center;'>Prepare as melhores bebidas e impressione o barman!</div></html>", SwingConstants.CENTER);
        mensagem.setFont(new Font("Garamond", Font.ITALIC, 22));
        mensagem.setForeground(new Color(210, 180, 140)); // Cor tan
        painelFundo.add(mensagem, BorderLayout.CENTER);

        //Botão iniciar
        JButton btnIniciar = new JButton("Iniciar Jogo");
        btnIniciar.setFont(new Font("Garamond", Font.BOLD, 20));
        btnIniciar.setForeground(new Color(255, 248, 220));
        btnIniciar.setBackground(new Color(80, 50, 35));
        btnIniciar.setFocusPainted(false);
        btnIniciar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(133, 87, 58), 2),
            BorderFactory.createEmptyBorder(10, 40, 10, 40)
        ));
        
        btnIniciar.addActionListener(e -> {
            dispose(); 
            new JanelaPrincipal().setVisible(true); 
        });

        //Ajeitando a proporção do botão
        JPanel painelBotao = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelBotao.setOpaque(false); 
        painelBotao.add(btnIniciar);
        
        painelFundo.add(painelBotao, BorderLayout.SOUTH);
        
        setContentPane(painelFundo);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaInicial().setVisible(true));
    }
}