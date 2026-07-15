package abstract_factory_method.checkboxes;

public class MacOSCheckBox implements CheckBox {
    @Override
    public void paint() {
        System.out.println("This is mac os checkbox paint");
    }
}
