package Exceptions;

public class OperationNotFoundException extends Exception{
    public OperationNotFoundException(){
        super("operation not found");
    }
}
