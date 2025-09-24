package projetofinal;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


//Classe para os calculos dos pontos
public class LogicaJogo {

    public int calcularPontuacao(List<Ingrediente> mistura) {
        if (mistura.isEmpty()) {
            return 0;
        }

        int pontuacao = 50; 
        Set<Propriedade> propriedadesDaMistura = new HashSet<>();
        for (Ingrediente ing : mistura) {
            propriedadesDaMistura.addAll(ing.getPropriedades());
        }

        
        if (propriedadesDaMistura.contains(Propriedade.CÍTRICO) && propriedadesDaMistura.contains(Propriedade.DOCE)) {
            pontuacao += 20; 
        }
        if (propriedadesDaMistura.contains(Propriedade.FORTE) && propriedadesDaMistura.contains(Propriedade.FRUTADO)) {
            pontuacao += 15;
        }

        
        if (propriedadesDaMistura.contains(Propriedade.CÍTRICO) && propriedadesDaMistura.contains(Propriedade.LACTEO)) {
            pontuacao -= 50; 
        }
        long contagemFortes = mistura.stream().filter(i -> i.getPropriedades().contains(Propriedade.FORTE)).count();
        if (contagemFortes > 1) {
            pontuacao -= 30; 
        }

        // --- REGRAS DE BASE ---
        boolean temBaseAlcoolica = propriedadesDaMistura.contains(Propriedade.ALCOOLICA);
        boolean temBaseNaoAlcoolica = propriedadesDaMistura.contains(Propriedade.NAO_ALCOOLICA);
        if (temBaseAlcoolica || temBaseNaoAlcoolica) {
            pontuacao += 10; 
        }
        long contagemBasesAlcoolicas = mistura.stream().filter(i -> i.getPropriedades().contains(Propriedade.ALCOOLICA)).count();
        if (contagemBasesAlcoolicas > 1) {
            pontuacao -= 25; 
        }
        
        
        int numIngredientes = mistura.size();
        if (numIngredientes >= 4 && numIngredientes <= 5) {
            pontuacao -= 5; 
        } else if (numIngredientes > 5) {
            pontuacao -= (numIngredientes - 5) * 10; 
        }
        
        
        return Math.max(0, Math.min(pontuacao, 100));
    }
}