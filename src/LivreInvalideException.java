public class LivreInvalideException extends Exception {
    public int nb;

    public LivreInvalideException(int nb) {
        this.nb = nb;
    }
}