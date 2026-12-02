package Exceptions;

public class PackageNotFoundException extends Exception{
    public PackageNotFoundException(){
        super("package not found");
    }
}
