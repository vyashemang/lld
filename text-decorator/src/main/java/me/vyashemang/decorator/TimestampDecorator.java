package me.vyashemang.decorator;

import me.vyashemang.text.Text;

import java.time.LocalDate;

public class TimestampDecorator extends Decorator {
    private Text text;

    public TimestampDecorator(Text text) {
        this.text = text;
    }

    @Override
    public String getProcessedText() {
        LocalDate currentDate = LocalDate.now();

        return text.getProcessedText() + currentDate;
    }
}
