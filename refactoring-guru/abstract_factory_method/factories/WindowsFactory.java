package abstract_factory_method.factories;

import abstract_factory_method.buttons.Button;
import abstract_factory_method.checkboxes.CheckBox;
import abstract_factory_method.checkboxes.WindowsCheckBox;
import abstract_factory_method.buttons.WindowsButton;

public class WindowsFactory implements GUIFactory{

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new WindowsCheckBox();
    }
    
}
