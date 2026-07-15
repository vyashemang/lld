package abstract_factory_method.buttons;

public class MacOSButton implements Button {
    @Override
    public void paint() {
        System.out.println("This is mac button paint");
    }
}
