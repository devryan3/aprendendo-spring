package _ryandev.com.aprendendospring.exceptions;

public class ConflictEception extends RuntimeException {

    public ConflictEception(String mensagem)        {
        super(mensagem);
    }

    public ConflictEception(String mensagem, Throwable throwable){
        super(mensagem);
    }
}