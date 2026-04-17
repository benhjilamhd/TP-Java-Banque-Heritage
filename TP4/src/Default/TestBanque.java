package Default;

public class TestBanque {
    public static void main(String[] args) {
        Compte[] comptes = new Compte[4];

        comptes[0] = new CompteCourant("C1", "Alice", 1000, 500);
        comptes[1] = new CompteEpargne("E1", "Bob", 2000, 0.05);
        comptes[2] = new ComptePremium("P1", "Charlie", 5000, 1000);
        comptes[3] = new CompteCourant("C2", "David", 300, 200);

        for (Compte c : comptes) {
            c.deposer(100);
            c.retirer(50);
            c.afficher();
        }

        System.out.println("\n--- Filtrage: Comptes Epargne uniquement ---");
        for (Compte c : comptes) {
            if (c instanceof CompteEpargne) {
                c.afficher();
                // Exemple de Downcasting pour appeler une méthode spécifique
                ((CompteEpargne) c).calculerInteret();
            }
        }
    }
}