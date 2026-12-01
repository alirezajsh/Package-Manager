package model;

import model.Queue;

public class MyPackage {
    private String name;
    private MyPackage[] dependencies;
    private int dependenciesNumber;
    
    public MyPackage(String name, MyPackage[] dependencies){
        this.name = name;
        this.dependencies = dependencies;
    }
    
    public String getName(){return this.name;}
    
}
