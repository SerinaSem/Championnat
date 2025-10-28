public class Main {
    public static void main(String[] args) {
 
        Ligue ligue1 = new Ligue(2, "Ligue 1");
        Ligue ligue2 = new Ligue(2, "Ligue 2");

        Club a = new Club("clubA");
        Club b = new Club("clubB");
        Club c = new Club("clubC");
        Club d = new Club("clubD");

        ligue1.ajoute(a);
        ligue1.ajoute(b);
        ligue2.ajoute(c);
        ligue2.ajoute(d);

        a.joueContre(d, 1, 1); 
        a.joueContre(b, 2, 2);
        c.joueContre(d, 4, 3);
        a.resultats();
        b.resultats();
        c.resultats();
        d.resultats();

        System.out.println(a.mieuxClasse(d));


        System.out.println("\nNombre total de matchs nuls : " + Club.getNbMatchsNuls());


/* System.out.println("=== Match ClubA 2 - 1 ClubB ===");
        a.joueContre(b, 2, 1);
        a.resultats();
        b.resultats();
        c.resultats();
        System.out.println();

        System.out.println("=== Match ClubA 1 - 0 ClubC ===");
        a.joueContre(c, 1, 0);
        a.resultats();
        b.resultats();
        c.resultats();
        System.out.println();

        System.out.println("=== Match ClubB 1 - 3 ClubC ===");
        b.joueContre(c, 1, 3);
        a.resultats();
        b.resultats();
        c.resultats();
        System.out.println();

        System.out.println("=== Positions des clubs ===");
        System.out.println(a.getNom() + " : position " + a.position());
        System.out.println(b.getNom() + " : position " + b.position());
        System.out.println(c.getNom() + " : position " + c.position());


        System.out.println("\n=== Vérification classement ===");
        System.out.println("ClubA mieuxClasse ClubC : " + a.mieuxClasse(b));
        System.out.println("ClubC mieuxClasse ClubA : " + b.mieuxClasse(a));
        System.out.println("ClubA mieuxClasse ClubB : " + a.mieuxClasse(c));
        System.out.println("ClubA mieuxClasse ClubA : " + a.mieuxClasse(a));*/
        
    }
}
