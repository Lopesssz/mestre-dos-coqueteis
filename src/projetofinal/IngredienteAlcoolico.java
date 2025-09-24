package projetofinal;

import java.util.Set;

//Subclasse dos Ingredientes
public class IngredienteAlcoolico extends Ingrediente {
    
    private double teorAlcoolico;

    
    public IngredienteAlcoolico(String nome, double teorAlcoolico, Set<Propriedade> propriedades) {
        super(nome, propriedades);
        this.teorAlcoolico = teorAlcoolico;
    }
    
    public IngredienteAlcoolico() {
        super();
    }

    @Override
    public String getDescricaoEfeito() {
        return "Adiciona um toque alcoólico (" + teorAlcoolico + "%).";
    }
    
    @Override
    public int calcularPontos() {
        return 20; 
    }
}