package Data;

import model.MyPackage;
import model.LinkList.*;

public class Data {
    public static MyPackage[] packages;
    public static SinglyLinkList<MyPackage> myPackage;

    static {
        MyPackage core    = new MyPackage("core", new MyPackage[]{});
        MyPackage utils   = new MyPackage("utils", new MyPackage[]{});
        MyPackage z       = new MyPackage("z", new MyPackage[]{});
        MyPackage t       = new MyPackage("t", new MyPackage[]{});
        MyPackage shared  = new MyPackage("shared", new MyPackage[]{});
        MyPackage isolated= new MyPackage("isolated", new MyPackage[]{});

        MyPackage lodash  = new MyPackage("lodash", new MyPackage[]{ utils });
        MyPackage net     = new MyPackage("net", new MyPackage[]{ core, shared });
        MyPackage ui      = new MyPackage("ui", new MyPackage[]{ core, utils, shared });
        MyPackage logger  = new MyPackage("logger", new MyPackage[]{ utils });
        MyPackage y       = new MyPackage("y", new MyPackage[]{ t, z });
        MyPackage x       = new MyPackage("x", new MyPackage[]{ y });

        MyPackage app     = new MyPackage("app", new MyPackage[]{ lodash, net, ui });
        MyPackage dashboard = new MyPackage("dashboard", new MyPackage[]{ app, logger });

        MyPackage cycle1 = new MyPackage("cycle1", new MyPackage[]{});
        MyPackage cycle2 = new MyPackage("cycle2", new MyPackage[]{ cycle1 });
        MyPackage cycle3 = new MyPackage("cycle3", new MyPackage[]{ cycle2 });
        cycle1.setDependencies(new MyPackage[]{ cycle3 });

        MyPackage selfref = new MyPackage("selfref", new MyPackage[]{});
        selfref.setDependencies(new MyPackage[]{ selfref });

        MyPackage ghost = new MyPackage("ghost", new MyPackage[]{});
        MyPackage broken = new MyPackage("broken", new MyPackage[]{ utils, ghost });

        MyPackage deepsafe = new MyPackage("deepsafe", new MyPackage[]{ utils });
        MyPackage deepcycle = new MyPackage("deepcycle", new MyPackage[]{ cycle2 });

        packages = new MyPackage[]{
            app, dashboard, lodash, net, ui, logger,
            core, utils, shared, z, t, y, x,
            isolated, cycle1, cycle2, cycle3,
            selfref, broken, deepsafe, deepcycle
        };

        myPackage = new SinglyLinkList<MyPackage>();
    }
}