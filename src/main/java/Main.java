

import java.awt.Color;

import bandeau.Bandeau;
import java.awt.Font;

import annimation.Effet;
import annimation.ScenarioEffet;

public class Main {


    public static void main(String[] args) {

        Bandeau b = new Bandeau();

        Font font_original = b.getFont();
        Color back_original = b.getBackground();
        Color fore_original = b.getForeground();


        ScenarioEffet scenario = new ScenarioEffet();

        Effet F1 = new annimation.Zoom("Bienvenue dans le bandeau", 100, 5, 12, 40);
        Effet F2 = new annimation.Clignotant("Amusez-vous bien!", 6, 200);
        Effet F3 = new annimation.Zoom("Au revoir!", 100, 5, 12, 40);


        scenario.ajouterEffet(F1,1);
        scenario.ajouterEffet(F2,2);
        scenario.ajouterEffet(F3,3);   
        scenario.jouer(b);
        b.setFont(font_original);
        b.setBackground(back_original);
        b.setForeground(fore_original);
        b.setMessage("Terminé");
        b.sleep(1000);
        b.close();
        
    }
    
}
