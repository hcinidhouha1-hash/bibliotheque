public class bibliotheque {
    public int stock;

    public bibliotheque(int stock) throws LivreInvalideException {
        if (stock < 0) {
            throw new LivreInvalideException(stock);
        }
        this.stock = stock;
    }

    public void emprunter(int nb) throws StockInsuffisantException {
        if (nb > stock) {
            throw new StockInsuffisantException(nb);
        }
        stock = stock - nb;
    }
}