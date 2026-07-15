package me.vyashemang.decorator;

import me.vyashemang.text.Text;

public class CompressionDecorator extends Decorator {
    private Text text;

    public CompressionDecorator(Text text) {
        this.text = text;
    }

    private String compress(String text) {
        return text + "compressed";
    }

    @Override
    public String getProcessedText() {
        return compress(text.getProcessedText());
    }
}
