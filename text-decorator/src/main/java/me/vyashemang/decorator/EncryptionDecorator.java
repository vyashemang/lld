package me.vyashemang.decorator;

import me.vyashemang.text.Text;

public class EncryptionDecorator extends Decorator {

    private Text text;

    public EncryptionDecorator(Text text) {
        this.text = text;
    }

    private String encrypt(String plainText) {
        return plainText + "encrypted";
    }

    @Override
    public String getProcessedText() {
        return encrypt(text.getProcessedText());
    }
}
