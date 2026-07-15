package factory_method.buttons;

public class HtmlButton implements Button {

    @Override
    public void render() {
        System.out.println("this is html button");
        onClick();
    }

    @Override
    public void onClick() {
        System.out.println("html button clicked");
    }

}