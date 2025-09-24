package projetofinal;

import java.util.Set;

//Clasee Ingredientes
public abstract class Ingrediente implements Avaliavel {

    private String nome;
    private Set<Propriedade> propriedades; 
    private String caminhoImagem;

    
    public Ingrediente(String nome, Set<Propriedade> propriedades) {
        this.nome = nome;
        this.propriedades = propriedades;
    }
    
    public Ingrediente() {
        this.nome = "Ingrediente Desconhecido";
        this.propriedades = Set.of(); 
    }

    public String getNome() {
        return nome;
    }
    
    public Set<Propriedade> getPropriedades() {
        return propriedades;
    }
    public String getCaminhoImagem() { 
        return this.caminhoImagem;
    }
    
    public abstract String getDescricaoEfeito();
}