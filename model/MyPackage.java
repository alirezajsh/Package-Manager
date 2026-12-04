package model;

import java.util.Objects;

import model.Queue;

public class MyPackage {
    private String name;
    private MyPackage[] dependencies;
    private int dependenciesNumber;
    private int index;
    
    public MyPackage(String name, MyPackage[] dependencies){
        this.name = name;
        this.dependencies = dependencies;
        this.dependenciesNumber = dependencies.length;
        this.index = dependenciesNumber;
    }

    public MyPackage(String name, MyPackage[] dependencies, int index){
        this(name, dependencies);
        this.index = 0;
    }
    
    public String getName(){return this.name;}
    public MyPackage[] getDependencies(){return this.dependencies;}
    
    @Override 
    public boolean equals(Object o){
        if(o ==null || o.getClass() != getClass())return false;
        if (this == o) return true;
        MyPackage packge = (MyPackage) o;
        if(packge.getName().equals(this.name)) return true;
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    public void installDependencies(MyPackage p){
        this.dependencies[index] = p;
        index++;
    }

    @Override 
    public String toString(){
        return this.name;
    }

    public void setDependencies(MyPackage[] dep){this.dependencies = dep;}
}
