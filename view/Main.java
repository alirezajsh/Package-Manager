package view;

import controllers.Controller;
import java.util.Scanner;
import Data.Data;
import model.MyPackage;

/* 
javac -d bin view/Main.java                                                                                   
java -cp bin view.Main
*/

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("=============================================\n" + "   Package Manager Simulator  v1.0\n" +"=============================================\n" +"Type 'help' to see the list of commands.");
        
        String operation;
        String packge;
        String answer;
        String userAnswer;
        String controllerAnswer;
        String doOperationAnswer;
        while(true){
            System.out.print(">>>");
            operation = scanner.next();
            if(operation.equals("help")){
                System.out.println("================ AVAILABLE COMMANDS ================\n" +"  install <package>   Install a package\n" +"  remove  <package>   Remove an installed package\n" +"  list                Show all available packages\n" +"  history             Show successful commands\n" +"  help                Show this help menu\n" +"  exit                Exit the simulator\n" +"====================================================");
            }else if(operation.equals("install")){
                packge = scanner.next();
                controllerAnswer = Controller.getAnswer(operation, packge);
                if(controllerAnswer.equals("success")){
                    System.out.print("Do you want to install " + packge + " ?[y/n]:");
                    userAnswer = scanner.next();
                    if(userAnswer.equals("y") || userAnswer.equals("Y")){
                        doOperationAnswer = Controller.doOperation(operation, packge);
                        System.out.println(doOperationAnswer);
                    }
                }else {
                    System.out.println(controllerAnswer);
                }
            }else if(operation.equals("remove")){
                packge = scanner.next();
                controllerAnswer = Controller.getAnswer(operation, packge);
                if(controllerAnswer.equals("success")){
                    System.out.print("Do you want to remove " + packge + " ?[y/n]:");
                    userAnswer = scanner.next();
                    if(userAnswer.equals("y") || userAnswer.equals("Y")){
                        controllerAnswer = Controller.doOperation(operation,  packge);
                        if (controllerAnswer.equals("success")){
                            System.out.print("the package was removed");
                        }else {
                            System.out.println(controllerAnswer);
                        }
                    }
                }else {
                    System.out.println(controllerAnswer);
                }
            }else if(operation.equals("list")){
                controllerAnswer = Controller.doOperation("list", null);
                if(controllerAnswer.equals(""))
                    System.out.println("No Package");
                else 
                    System.out.println(controllerAnswer);
            }else if(operation.equals("history")){
                System.out.println(Controller.doOperation("history", null));
            }else if(operation.equals("exit")){
                System.out.print("Do you want to exit the Program?[y/n]: ");
                if(scanner.next().equals("y")){
                    System.exit(0);
                }
            }else {
                System.out.println("unvalid operation");
            }
            System.out.println("installed Package: " + Data.myPackage);
            System.out.print("packages: ");
            for(MyPackage p : Data.packages){
                System.out.print(p + " ");
            }
            System.out.println();
            System.out.println("Dependencies: "+Controller.dependencies);
            System.out.println("Packages: " + Controller.packages);
        }
        
        
    }
}
