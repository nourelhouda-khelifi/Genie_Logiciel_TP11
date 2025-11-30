package annimation;

import bandeau.Bandeau;
import java.awt.Color;

public class Clignotant implements Effet {


    private  String message;
    private int nb;
    private int delai;


    public Clignotant( String message, int nb, int delai) {
        this.message = message;
        this.nb = nb;
        this.delai = delai;
    }



    public Clignotant(String message) {
        this(message,6,200);
    }

    @Override
    public void jouer(Bandeau b) {
        Color o=b.getForeground();
        for (int i = 0; i < nb; i++) {
            b.setForeground(Color.RED);
            b.setMessage("test");
            b.sleep(delai);
            b.setForeground(Color.BLUE);
            b.setMessage(message);
            b.sleep(delai);
        }
        b.setForeground(o);
    }
    
}
