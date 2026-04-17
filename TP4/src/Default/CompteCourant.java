package Default;

public class CompteCourant extends Compte {
    private double decouvertAutorise;

    public CompteCourant(String numero, String titulaire, double solde, double decouvertAutorise) {
        super(numero, titulaire, solde);
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    public void retirer(double montant) {
        if (solde + decouvertAutorise >= montant) {
            solde -= montant;
        }
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println(" | Découvert autorisé: " + decouvertAutorise);
    }
}