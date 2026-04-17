package Default;

public class ComptePremium extends Compte {
    private double plafondRetrait;

    public ComptePremium(String numero, String titulaire, double solde, double plafondRetrait) {
        super(numero, titulaire, solde);
        this.plafondRetrait = plafondRetrait;
    }

    @Override
    public void retirer(double montant) {
        if (montant <= plafondRetrait && solde >= montant) {
            solde -= montant;
        }
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println(" | Plafond de retrait: " + plafondRetrait);
    }
}