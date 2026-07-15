package abstract_factory_method.factories;

import abstract_factory_method.buttons.Button;
import abstract_factory_method.buttons.MacOSButton;
import abstract_factory_method.checkboxes.CheckBox;
import abstract_factory_method.checkboxes.MacOSCheckBox;

public class MacOSFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new MacOSButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new MacOSCheckBox();
    }
}
