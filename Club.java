public class Club {
    private String nom;
    private Ligue ligue;

    private int matchesJoues;
    private int points;
    private int butsPour;
    private int butsContre;

    private static int nbMatchsNuls = 0;


    public Club(String nom)
    {
        this.nom = nom;
        this.ligue = null;
        this.matchesJoues = 0;
        this.points = 0;
        this.butsPour = 0;
        this.butsContre = 0;
    }

    public String getNom() {
        return nom;
    }
    public Ligue getLigue() {
        return ligue;
    }
    public void setLigue(Ligue ligue) {
        this.ligue = ligue;
    } 

    public void resultats(){
        int goalaverage = butsPour - butsContre;
        
        System.out.println("Club: " + nom + 
                           " | Matches joués: " + matchesJoues +
                           " | Points: " + points + 
                           " | Goal average: " + goalaverage);
    }

    public boolean mieuxClasse(Club c){
        if (c == null || this == c) return false;
        if (this.points > c.points) return true;
        if (this.points == c.points) {
            int thisGoalAverage = this.butsPour - this.butsContre;
            int cGoalAverage = c.butsPour - c.butsContre;
            return thisGoalAverage > cGoalAverage;
        }
        return false;
    }

    private boolean memeLigue(Club c) {
        return this.ligue != null && c.ligue != null && this.ligue == c.ligue;
    }

    private void majStats(int butsMarques, int butsEncaisses) {
        this.matchesJoues++;
        this.butsPour += butsMarques;
        this.butsContre += butsEncaisses;
    }

    public boolean joueContre(Club c, int s1, int s2){
        if (!memeLigue(c)) {
            System.out.println("Les clubs ne sont pas dans la même ligue.");
            return false;
        }

        this.majStats(s1, s2);
        c.majStats(s2, s1);

        if (s1 > s2) {
            this.points += 3;
        } else if (s1 < s2) {
            c.points += 3;
        } else {
            this.points += 1;
            c.points += 1;
            nbMatchsNuls++;
        }
        return true;
    }

    public int position() {
        if (ligue == null) {
            throw new IllegalStateException("Le club n'appartient à aucune ligue.");
        }
        int rang = 1;
        for (Club autre : ligue.getClubs()) {
            if (autre.mieuxClasse(this)) {
                rang++;
            }
        }
        return rang;
    }

    public static int getNbMatchsNuls() {
        return nbMatchsNuls;
    }
}