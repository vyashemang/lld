package abstract_factory_method.factories;

import abstract_factory_method.buttons.Button;
import abstract_factory_method.checkboxes.CheckBox;

public interface GUIFactory {
    Button createButton();
    CheckBox createCheckBox();
}
