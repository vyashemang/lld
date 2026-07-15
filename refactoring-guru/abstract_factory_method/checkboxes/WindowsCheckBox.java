package abstract_factory_method.checkboxes;

public class WindowsCheckBox implements CheckBox{
    @Override
    public void paint() {
        System.out.println("This is windows checkbox paint");
    }
}
