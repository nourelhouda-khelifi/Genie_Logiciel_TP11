package annimation;

public class Entree {
    private Effet effet;
    private int rep;
    public Entree(Effet effet, int rep) {
        this.effet = effet;
        this.rep = rep;
    }


    public int getRep() {
        return rep;
    }
    public Effet getEffet() {
        return effet;
    }
    
}
