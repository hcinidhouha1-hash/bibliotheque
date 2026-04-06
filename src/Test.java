public class Test {
    public static void main(String[] args) {
        try {
            bibliotheque b = new bibliotheque(10);
            System.out.println("Stock initial : " + b.stock);

            b.emprunter(5);
            System.out.println("Stock après emprunt : " + b.stock);

        } catch (LivreInvalideException | StockInsuffisantException e) {
            if (e instanceof LivreInvalideException) {
                System.out.println("Erreur : stock invalide = " + ((LivreInvalideException) e).nb);
            } else if (e instanceof StockInsuffisantException) {
                System.out.println("Erreur : quantité demandée = " + ((StockInsuffisantException) e).getQuantite());
            }
        }
    }
}