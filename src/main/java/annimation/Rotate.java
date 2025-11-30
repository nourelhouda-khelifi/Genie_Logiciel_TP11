package annimation;

import bandeau.Bandeau;

public class Rotate implements Effet {
    private String msg;
    private int delai;
    private int nb;
    public Rotate( String msg, int delai, int nb) {
        this.msg = msg;
        this.delai = delai;
        this.nb = nb;
    }
    public Rotate(String msg) {
        this(msg,100,10);
    }
    @Override
    public void jouer(Bandeau b) {
        b.setMessage(msg);
        for (int i = 0; i < nb; i++) {
            double angle = 2 * Math.PI / nb * i;
            b.setRotation(angle);
            b.sleep(delai);
        }
        b.setRotation(0);
    }
    
}
