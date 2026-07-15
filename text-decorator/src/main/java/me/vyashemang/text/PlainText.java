package me.vyashemang.text;

public class PlainText implements Text {
    private String text;

    public PlainText(String text) {
        this.text = text;
    }

    @Override
    public String getProcessedText() {
        return text;
    }
}
