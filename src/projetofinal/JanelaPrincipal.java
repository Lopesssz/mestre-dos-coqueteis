package projetofinal;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class JanelaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final int LIMITE_INGREDIENTES = 4;

    
    private static final Color COR_FUNDO_PAINEL = new Color(45, 30, 20, 180); 
    private static final Color COR_BORDA = new Color(210, 180, 140);         
    private static final Color COR_TEXTO_PRINCIPAL = new Color(255, 255, 240); 
    private static final Color COR_BOTAO_FUNDO = new Color(80, 50, 35);       
    private static final Color COR_BOTAO_TEXTO = COR_BORDA;

    private static final Font FONTE_TITULO = new Font("Georgia", Font.BOLD, 16);
    private static final Font FONTE_CORPO = new Font("Georgia", Font.PLAIN, 15);
    private static final Font FONTE_BOTAO = new Font("Georgia", Font.BOLD, 14);

    
    private final LogicaJogo logica = new LogicaJogo();
    private final List<Ingrediente> ingredientesDisponiveis = new ArrayList<>();
    private final List<Ingrediente> misturaAtual = new ArrayList<>();

    private JTextArea displayMistura;
    private JLabel labelFeedbackBarman;
    private JScrollPane scrollDisplay;
    private PainelComFundo painelFundo;
    
    public void trocarImagemDeFundo(String caminhoImagem) {
        if (painelFundo != null) {
            painelFundo.setImagemFundo(caminhoImagem);
        }
    }

   
    public JanelaPrincipal() {
        setTitle("Mestre dos Coquetéis");
        setSize(1536, 1024);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        painelFundo = new PainelComFundo("/recursos/default.gif");
        painelFundo.setLayout(new BorderLayout(20, 10));
        painelFundo.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setContentPane(painelFundo);

        inicializarIngredientes();

        
        JPanel painelDireito = new JPanel(new BorderLayout(10, 20));
        painelDireito.setOpaque(false);

        JPanel painelSuperiorDireito = new JPanel();
        painelSuperiorDireito.setLayout(new BoxLayout(painelSuperiorDireito, BoxLayout.Y_AXIS));
        painelSuperiorDireito.setOpaque(false);

        painelSuperiorDireito.add(criarPainelDisplay());
        painelSuperiorDireito.add(Box.createVerticalStrut(20)); 
        painelSuperiorDireito.add(criarPainelFeedback());

        painelDireito.add(painelSuperiorDireito, BorderLayout.CENTER);
        painelDireito.add(criarPainelAcoes(), BorderLayout.SOUTH);

        
        PainelIngredientesArrastaveis painelIngredientes = new PainelIngredientesArrastaveis(ingredientesDisponiveis, this);

        getContentPane().add(painelDireito, BorderLayout.EAST);
        getContentPane().add(painelIngredientes, BorderLayout.CENTER);
        
        
    }

    
    
    private JPanel criarPainelDisplay() {
        displayMistura = new JTextArea(8, 20);
        displayMistura.setEditable(false);
        displayMistura.setFont(FONTE_CORPO);
        displayMistura.setOpaque(false);
        displayMistura.setForeground(COR_TEXTO_PRINCIPAL);
        displayMistura.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        atualizarDisplayMistura();

        scrollDisplay = new JScrollPane(displayMistura);
        scrollDisplay.setOpaque(false);
        scrollDisplay.getViewport().setOpaque(false);
        scrollDisplay.setBorder(BorderFactory.createEmptyBorder());

        JPanel painelContainer = new JPanel(new BorderLayout());
        painelContainer.setBackground(COR_FUNDO_PAINEL);
        painelContainer.setBorder(BorderFactory.createLineBorder(COR_BORDA, 2));
        painelContainer.add(scrollDisplay, BorderLayout.CENTER);
        return painelContainer;
    }

    private JPanel criarPainelFeedback() {
        labelFeedbackBarman = new JLabel("O barman espera seu pedido...", SwingConstants.CENTER);
        labelFeedbackBarman.setFont(FONTE_TITULO);
        labelFeedbackBarman.setForeground(COR_TEXTO_PRINCIPAL);

        JPanel painelContainer = new JPanel(new BorderLayout());
        painelContainer.setBackground(COR_FUNDO_PAINEL);
        painelContainer.setBorder(BorderFactory.createLineBorder(COR_BORDA, 2));
        painelContainer.add(labelFeedbackBarman, BorderLayout.CENTER);
        return painelContainer;
    }

    private JPanel criarPainelAcoes() {
        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        painelAcoes.setOpaque(false);

        JButton btnServir = new JButton("Servir ao Barman");
        JButton btnLimpar = new JButton("Limpar Mistura");

        estilizarBotao(btnServir);
        estilizarBotao(btnLimpar);

        btnServir.addActionListener(e -> servirBebida());
        btnLimpar.addActionListener(e -> limparTudo());

        painelAcoes.add(btnServir);
        painelAcoes.add(btnLimpar);
        return painelAcoes;
    }

    

    void adicionarIngrediente(Ingrediente ing) {
        if (misturaAtual.size() < LIMITE_INGREDIENTES) {
            misturaAtual.add(ing);
            atualizarDisplayMistura();
            if (misturaAtual.size() >= LIMITE_INGREDIENTES) {
                labelFeedbackBarman.setText("<html><body style='width: 200px; text-align: center;'>Limite atingido! Sirva ou limpe.</body></html>");
            }
        } else {
            labelFeedbackBarman.setText("<html><body style='width: 200px; text-align: center;'>O limite é de " + LIMITE_INGREDIENTES + " ingredientes!</body></html>");
        }
    }

    private void limparTudo() {
        misturaAtual.clear();
        atualizarDisplayMistura();
        labelFeedbackBarman.setText("O barman espera um novo pedido...");
        painelFundo.setImagemFundo("/recursos/default.gif");
    }
    
    private void servirBebida() {
        if (misturaAtual.isEmpty()) {
            labelFeedbackBarman.setText("Você precisa adicionar algo primeiro!");
            return;
        }

        int pontuacao = logica.calcularPontuacao(misturaAtual);
        String feedbackFinal = "Pontuação: " + pontuacao + ". ";

        
        if (pontuacao == 100) {
            feedbackFinal += "Perfeição engarrafada!";
            painelFundo.setImagemFundo("/recursos/MuitoBom.gif"); 
        } else if (pontuacao >= 80) {
            feedbackFinal += "Uma obra de arte! Digno de um mestre.";
            painelFundo.setImagemFundo("/recursos/MuitoBom.gif"); 
        } else if (pontuacao >= 60) {
            feedbackFinal += "Muito bom! Uma combinação saborosa.";
            painelFundo.setImagemFundo("/recursos/MuitoBom.gif");
        } else if (pontuacao >= 40) {
            feedbackFinal += "Interessante... mas não peça de novo.";
            painelFundo.setImagemFundo("/recursos/ok.gif");
            
        } else if (pontuacao >= 20) {
            feedbackFinal += "Bebível. Com esforço.";
            painelFundo.setImagemFundo("/recursos/Ruim.gif");
        } else {
            feedbackFinal += "Você chama isso de bebida?!";
            painelFundo.setImagemFundo("/recursos/Ruim.gif");
        }

        labelFeedbackBarman.setText("<html><body style='width: 200px; text-align: center;'>" + feedbackFinal + "</body></html>");

        misturaAtual.clear();
        atualizarDisplayMistura();
    }

    

    private void inicializarIngredientes() {
        ingredientesDisponiveis.clear();
        
        ingredientesDisponiveis.add(new IngredienteAlcoolico("Vodka", 40.0, Set.of(Propriedade.FORTE, Propriedade.ALCOOLICA)));
        ingredientesDisponiveis.add(new IngredienteAlcoolico("Cachaça", 42.0, Set.of(Propriedade.FORTE, Propriedade.ALCOOLICA, Propriedade.DOCE)));
        ingredientesDisponiveis.add(new IngredienteNaoAlcoolico("Suco de Laranja", "Frutado", Set.of(Propriedade.FRUTADO, Propriedade.CÍTRICO, Propriedade.DOCE, Propriedade.NAO_ALCOOLICA)));
        ingredientesDisponiveis.add(new IngredienteNaoAlcoolico("Leite", "Lácteo", Set.of(Propriedade.LACTEO, Propriedade.NAO_ALCOOLICA)));
        ingredientesDisponiveis.add(new IngredienteAlcoolico("Licor de Café", 20.0, Set.of(Propriedade.AMARGO, Propriedade.DOCE, Propriedade.ALCOOLICA)));
        ingredientesDisponiveis.add(new IngredienteNaoAlcoolico("Limão", "Cítrico", Set.of(Propriedade.CÍTRICO, Propriedade.NAO_ALCOOLICA)));
    }

    private void atualizarDisplayMistura() {
        StringBuilder sb = new StringBuilder("--- Seu Coquetel ---\n\n");
        if (misturaAtual.isEmpty()) {
            sb.append(" O copo está vazio.");
        } else {
            for (Ingrediente ing : misturaAtual) {
                sb.append(" • ").append(ing.getNome()).append("\n");
            }
        }
        displayMistura.setText(sb.toString());
    }

    private void estilizarBotao(JButton botao) {
        botao.setFont(FONTE_BOTAO);
        botao.setBackground(COR_BOTAO_FUNDO);
        botao.setForeground(COR_BOTAO_TEXTO);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA, 1),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new JanelaPrincipal().setVisible(true);
        });
    }
}