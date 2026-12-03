package Data;


import model.MyPackage;
import model.LinkList.*;

public class Data {
    public static MyPackage[] packages;
    public static SinglyLinkList<MyPackage> myPackage;
    static{
        packages = new MyPackage[] {
            new MyPackage("app", new MyPackage[] {
                new MyPackage("lodash", new MyPackage[]{}),
                new MyPackage("express", new MyPackage[]{})
            }),
            new MyPackage("utils", new MyPackage[]{}),
            new MyPackage("standalone", new MyPackage[] { })
        };
        myPackage = new SinglyLinkList<MyPackage>();
    }
    
    
    
}
