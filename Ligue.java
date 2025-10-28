import java.util.ArrayList;
import java.util.List;

public class Ligue {
    private List<Club> clubs;  
    private int capacite;      
    private String nom;        

    public Ligue(int n) {
        this(n, "Ligue");
    }

    public Ligue(int n, String nom) {
        this.capacite = n;
        this.nom = nom;
        this.clubs = new ArrayList<>(n);
    }

    public void ajoute(Club c) {
        if (clubs.size() < capacite && !clubs.contains(c)) {
            clubs.add(c);
            c.setLigue(this);
        } 
    }

    public List<Club> getClubs() {
        return clubs;
    }
}

