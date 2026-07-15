package me.vyashemang.decorator;

import me.vyashemang.text.Text;

public class UpperCaseDecorator extends Decorator {

    private Text text;

    public UpperCaseDecorator(Text text) {
        this.text = text;
    }

    @Override
    public String getProcessedText() {
        return text.getProcessedText().toUpperCase();
    }
}
