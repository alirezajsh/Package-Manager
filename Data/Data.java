package Data;


import model.MyPackage;
import model.LinkList.*;

public class Data {
    public static MyPackage[] packages;
    public static SinglyLinkList<MyPackage> myPackage;

    static {
        MyPackage app        = new MyPackage("app", new MyPackage[]{});
        MyPackage lodash     = new MyPackage("lodash", new MyPackage[]{});
        MyPackage utils      = new MyPackage("utils", new MyPackage[]{});
        MyPackage standalone = new MyPackage("standalone", new MyPackage[]{});

        
        app.setDependencies(new MyPackage[]{ lodash, utils });
        utils.setDependencies(new MyPackage[]{ app });

  
        packages = new MyPackage[]{ app, utils, standalone };

        myPackage = new SinglyLinkList<MyPackage>();
    }
}