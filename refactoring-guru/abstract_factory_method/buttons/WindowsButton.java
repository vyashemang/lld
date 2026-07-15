package abstract_factory_method.buttons;

public class WindowsButton implements Button {

    @Override
    public void paint() {
        System.out.println("This is windows button paint");
    }

}
