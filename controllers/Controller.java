package controllers;

import java.util.Stack;
import model.*;
import Data.Data;
import model.LinkList.SinglyLinkList;
import Exceptions.*;


public class Controller{
    private static Stack<String> helpStack = new Stack<String>();
    private static Stack<String> stack = new Stack<String>();
    public static SinglyLinkList<MyPackage> dependencies = new SinglyLinkList<MyPackage>();
    public static SinglyLinkList<MyPackage> packages = new SinglyLinkList<MyPackage>();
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
            tempPackage = packge;
            if(tempIndex == -1) return "package not found";
            if(isPackageInstalled(packge) != -1) return "package already installed";
            String answer = hasCircle(Data.packages[tempIndex], null);
            if(!answer.equals("")) return "Circular Exception : " + answer;

            return "success";
        }else if(operation.equals("remove")){
            tempPackage = packge;
            tempIndex  = isPackageExist(packge);
            if(tempIndex == -1) return "package not Exist";
            if(isPackageInstalled(packge) == -1) return "package not installed";
            if(isNeeded(Data.packages[tempIndex])) return "the package was needed for another package";
            return "success";
        }else if(operation.equals("list")){
            return "success";
        }else {
            return "some thing went wrong";
        }
    }
    // for making the change what the user want
    public static String doOperation(String operation, String packge){
        StringBuilder sb = new StringBuilder("");
        if(operation.equals("install")){
            sb.append(install(tempIndex));
            
            stack.push("install " + packge);
            return "the " + sb.toString() + " was installed";
        }else if(operation.equals("remove")){
            remove(tempIndex);
            stack.push("remove " + packge);
            return "the " + packge + " was removed";
        }else if(operation.equals("list")){
            return getList();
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

    static String install(int index){
        StringBuilder sb = new StringBuilder("packages: ");
        Data.myPackage.add(Data.packages[index]);
        dependencies.remove(Data.packages[index]);
        packages.add(Data.packages[index]);
        sb.append(Data.packages[index]+", ");
        if(Data.packages[index].getDependencies().length == 0){
            return sb.toString();
        }
        MyPackage[] ps = Data.packages[index].getDependencies();
        for(int i = 0;i < ps.length;i++){
            sb.append(installDependencie(Data.packages[index].getDependencies()[i]));
        }

        return sb.toString();
    }

    static String installDependencie(MyPackage p){
        StringBuilder sb = new StringBuilder("");
        sb.append(p.getName()+ ", ");
        if(!dependencies.isExit(p)) dependencies.add(p);
        if(p.getDependencies().length == 0)return sb.toString();
        Queue<MyPackage> queue = getQueue(p);
        while(!queue.isEmpty()){
            sb.append(installDependencie(queue.dequeue()));

        }
        return sb.toString();
    }

    static void remove(int i){
        Data.myPackage.remove(Data.packages[i]);
        packages.remove(Data.packages[i]);
        for(MyPackage p : Data.packages[i].getDependencies()){
            if(!isDependencyNeeded(p, Data.packages[i])){
                remove(p, Data.packages[i]);
            }
        }
    }
    static void remove(MyPackage packge, MyPackage root){
        Data.myPackage.remove(packge);
        dependencies.remove(packge);
        for(MyPackage p : packge.getDependencies()){
            if(!isDependencyNeeded(p, root)){
                remove(p, root);
            }
        }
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
        Queue<String> queue = new Queue<String>();
        for(int i = 0;i < Data.packages[index].getDependencies().length;i++){
            queue.enqueue(Data.packages[i].getDependencies()[i].getName());
        }
        return queue;
    }

    static Queue<MyPackage> getQueue(MyPackage p){
        MyPackage packge;
        Queue<MyPackage> queue = new Queue<MyPackage>();
        for(int i = 0;i < p.getDependencies().length;i++){
            packge = p.getDependencies()[i];
            queue.enqueue(packge);
        }
        return queue;
    }

    static String hasCircle(MyPackage packge, SinglyLinkList<MyPackage> linkList){
        if(linkList == null) linkList = new SinglyLinkList<MyPackage>();
        String answer;
        for(MyPackage p : linkList){
            if(p.equals(packge)){
                return linkList.toString()+ "->" + p;
            }
        }
        linkList.add(packge);
        for(int i = 0;i < packge.getDependencies().length;i++){
            
            answer = hasCircle(packge.getDependencies()[i], linkList);
            if(!answer.equals("")){
                return answer;
            }
        }
        linkList.remove(packge);
        return "";
    }


    static String getList(){
        StringBuilder sb = new StringBuilder("");
        for(MyPackage p : packages){
            sb.append(p.getName() + " (direct)\n");
            
        }
        for(MyPackage p : dependencies){
            sb.append(p.getName() + " (dependency)\n");
        }

        return sb.toString();
    }

    static boolean isNeeded(MyPackage pck){
        for(MyPackage p : Data.myPackage){
            if(!p.equals(pck)){
                if(isExist(pck, p)) return true;
            }
        }
        return false;
    }

    static boolean isExist(MyPackage p1, MyPackage p2){
        for(MyPackage p : p2.getDependencies()){
            if(p1.equals(p)){
                return true;
            }
            if(isExist(p1, p)) return true;
        }
        return false;
    }

    static boolean isDependencyNeeded(MyPackage dep, MyPackage root){
        for(MyPackage p : Data.packages){
            if(!p.equals(root)){
                if(isExist(dep, p)) return true;
            }
        }
        return false;
    }
}