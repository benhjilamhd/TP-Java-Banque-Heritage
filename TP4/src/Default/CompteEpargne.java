package Default;

public class CompteEpargne extends Compte {
    private double tauxInteret;

    public CompteEpargne(String numero, String titulaire, double solde, double tauxInteret) {
        super(numero, titulaire, solde);
        this.tauxInteret = tauxInteret;
    }

    public void calculerInteret() {
        solde += solde * tauxInteret;
    }

    @Override
    public void retirer(double montant) {
        if (solde >= montant) {
            solde -= montant;
        }
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println(" | Taux d'intérêt: " + tauxInteret);
    }
}