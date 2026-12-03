package _ryandev.com.aprendendospring.exceptions;

public class ResouseNotFoundException extends RuntimeException {

    public ResouseNotFoundException(String mensagem) {
        super (mensagem);
    }
    public ResouseNotFoundException(String mensagem, Throwable throwable) {
        super(mensagem, throwable);
    }
}
