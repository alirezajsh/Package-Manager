package controllers;

import java.util.Stack;
import model.*;
import Data.Data;
import model.LinkList.SinglyLinkList;


public class Controller{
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

    public static boolean getAnswer(String operation, String packge){
        if(operation.equals("install")){
            tempIndex = isPackageExist(packge);
            if(tempIndex == -1) return false;
        }else if(operation.equals("remove")){
            tempIndex  = isPackageInstalled(packge);
            if(tempIndex == -1) return false;
        }else if(operation.equals("list")){
            
        }
        return true;
    }
    
    public static String doOperation(String operation){
        if(operation.equals("install")){
            
            stack.push("install " + tempPackage);
        }else if(operation.equals("remove")){
            
            stack.push("remove " + tempPackage);
        }else if(operation.equals("list")){
            stack.push("list");
        }else if(operation.equals("history")){
            stack.push("history");
        }else {
            
        }
        return "";
    }
    
    public static int isPackageExist(String name){
        for(int i = 0;i < Data.packages.length;i++){
            if(Data.packages[i].getName().equals(name)){
                return i;
            }
        }
        return -1;
    }
    
    
    public static int isPackageInstalled(String name){
        for(int i = 0;i < Data.myPackage.length;i++){
            if(Data.myPackage[i].getName().equals(name)){
                return i;
            }
        }
        return -1;
    }


}