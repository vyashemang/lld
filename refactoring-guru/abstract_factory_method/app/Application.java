package abstract_factory_method.app;

import abstract_factory_method.buttons.Button;
import abstract_factory_method.checkboxes.CheckBox;
import abstract_factory_method.factories.GUIFactory;

public class Application {
    private Button button;
    private CheckBox checkBox;

    public Application(GUIFactory factory) {
        button = factory.createButton();
        checkBox = factory.createCheckBox();
    }

    public void paint() {
        button.paint();
        checkBox.paint();
    }

}
