public class Controller{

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

    
}