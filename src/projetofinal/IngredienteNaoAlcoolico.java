package projetofinal;

import java.util.Set;

//Subclasse dos ingredientes
public class IngredienteNaoAlcoolico extends Ingrediente {

    private String saborPrincipal;

    
    public IngredienteNaoAlcoolico(String nome, String saborPrincipal, Set<Propriedade> propriedades) {
        super(nome, propriedades);
        this.saborPrincipal = saborPrincipal;
    }

    public IngredienteNaoAlcoolico() {
        super();
    }

    @Override
    public String getDescricaoEfeito() {
        return "Contribui com um sabor " + this.saborPrincipal + ".";
    }
    
    @Override
    public int calcularPontos() {
        return 10;
    }
}