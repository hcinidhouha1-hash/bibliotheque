public class StockInsuffisantException extends Exception {
    private int quantite;

    public StockInsuffisantException(int quantite) {
        this.quantite = quantite;
    }

    public int getQuantite() {
        return quantite;
    }
}