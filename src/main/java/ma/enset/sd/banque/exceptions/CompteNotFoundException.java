package ma.enset.sd.banque.exceptions;

public class CompteNotFoundException extends RuntimeException {
    public CompteNotFoundException(Long id) {
        super("Compte introuvable : " + id);
    }
}
