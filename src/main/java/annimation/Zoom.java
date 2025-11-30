package annimation;

import bandeau.Bandeau;
import java.awt.Font;

public class Zoom implements Effet {
    private int delai;
    private String message;
    private int step;
    private int MaxS;
    private int MinsS;


    public Zoom(String message, int delai, int step, int MinsS, int MaxS) {
        this.delai = delai;
        this.message = message;
        this.step = step;
        this.MaxS = MaxS;
        this.MinsS = MinsS;
    }


    public Zoom(String message) {
        this(message, 100, 5, 12, 40);
    }


    @Override
    public void jouer(Bandeau b) {
       Font F= b.getFont();
       b.setMessage(message);
         for (int i = MinsS; i <= MaxS; i += step) {
              b.setFont(new Font("Dialog", Font.BOLD, i));
              b.sleep(delai);
         }
         for (int i = MaxS; i >= MinsS; i -= step) {
              b.setFont(new Font("Dialog", Font.BOLD, i));
              b.sleep(delai);
         }
         b.setFont(F);
    }
    
}
