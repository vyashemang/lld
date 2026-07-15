package factory_method.buttons;

public class WindowsButton implements Button {

    @Override
    public void render() {
        System.out.println("this is windows button");
        onClick();
    }

    @Override
    public void onClick() {
        System.out.println("windows button was clicked");
    }

}
