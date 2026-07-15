package abstract_factory_method;

import abstract_factory_method.app.Application;
import abstract_factory_method.factories.GUIFactory;
import abstract_factory_method.factories.MacOSFactory;
import abstract_factory_method.factories.WindowsFactory;

public class Demo {

    private static Application configureApplication() {
        Application application;
        GUIFactory factory;

        String osName = System.getProperty("os.name").toLowerCase();

        if (osName.equals("mac")) {
            factory = new MacOSFactory();
        } else {
            factory = new WindowsFactory();
        }

        application = new Application(factory);
        return application;
    }

    public static void main(String[] args) {
        Application app = configureApplication();
        app.paint();
    }
}
