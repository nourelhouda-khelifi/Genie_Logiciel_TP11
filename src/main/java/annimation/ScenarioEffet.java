package annimation;

import java.util.List;
import java.util.ArrayList;

public class ScenarioEffet {
    private List<Entree> entrees;

    public ScenarioEffet() {
        this.entrees = new ArrayList<>();
    }

    public void ajouterEffet(Effet effet, int repetition) {
        if (repetition <= 0) {
            throw new IllegalArgumentException("La répétition doit être un entier positif.");
        }
        Entree entree = new Entree(effet, repetition);
        entrees.add(entree);
    }

    public void jouer(bandeau.Bandeau b) {
        for (Entree entree : entrees) {
            for (int i = 0; i < entree.getRep(); i++) {
                entree.getEffet().jouer(b);
            }
        }
    }

    
}