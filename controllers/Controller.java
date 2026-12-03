package controllers;

import java.util.Stack;
import model.*;
import Data.Data;
import model.LinkList.SinglyLinkList;
import Exceptions.*;


public class Controller{
    private static Stack<String> helpStack = new Stack<String>();
    private static Stack<String> stack = new Stack<String>();
    private static Queue<String> queue = new Queue<String>();
    
    private static SinglyLinkList<MyPackage> packages = new SinglyLinkList<MyPackage>();
    static int tempIndex;
    static String tempPackage;
    
    private static Controller controller;
    public static Controller getController(){
        if(controller == null){
            controller = new Controller();
            return controller;
        }
        return controller;
    }

    private Controller(){

    }
    // for prevalidation
    public static String getAnswer(String operation, String packge){
        if(operation.equals("install")){
            tempIndex = isPackageExist(packge);
            if(tempIndex == -1) return "package not found";
            if(isPackageInstalled(packge) != -1) return "package already installed";
            return "success";
        }else if(operation.equals("remove")){
            tempIndex  = isPackageInstalled(packge);
            if(tempIndex == -1) return "package not installed";
            return "success";
        }else if(operation.equals("list")){
            return "success";
        }else {
            return "some thing went wrong";
        }
    }
    // for making the change what the user want
    public static String doOperation(String operation, String packge){
        if(operation.equals("install")){
            install(tempIndex);
            queue = getListOfPackage(tempIndex);
            while(!queue.isEmpty()){
                
            }
            stack.push("install " + tempPackage);
            return "the " + packge + " was installed";
        }else if(operation.equals("remove")){
            remove(tempIndex);
            stack.push("remove " + tempPackage);
            return "the " + packge + " was removed";
        }else if(operation.equals("list")){
            
        }else if(operation.equals("history")){
            return getHistory();
        }
        return "some thing went wrong";
    }
    // function for finding a package in all package
    static int isPackageExist(String name){
        for(int i = 0;i < Data.packages.length;i++){
            if(Data.packages[i].getName().equals(name)){
                return i;
            }
        }
        return -1;
    }
    
    // find the package in the installed package
    static int isPackageInstalled(String name){
        for(int i = 0;i < Data.myPackage.getSize();i++){
            if(Data.myPackage.get(i).getName().equals(name)){
                return i;
            }
        }
        return -1;
    }

    static void install(int i){
        Data.myPackage.add(Data.packages[i]);
    }

    static void remove(int i){
        Data.myPackage.remove(Data.packages[i]);
    }

    static String getHistory(){
        StringBuilder sb = new StringBuilder("");
        while(!stack.isEmpty()) {
            helpStack.push(stack.pop());
            sb.append(helpStack.peek() + "\n");
        }
        while(!helpStack.isEmpty()){
            stack.push(helpStack.pop());
        }
        return sb.toString();
    }

    static Queue<String> getListOfPackage(int index){
        Queue<String> queue = new Queue();
        for(int i = 0;i < Data.packages[index].getDependencies().length;i++){
            queue.enqueue(Data.packages[i].getDependencies()[i].getName());
        }
        return queue;
    }
}