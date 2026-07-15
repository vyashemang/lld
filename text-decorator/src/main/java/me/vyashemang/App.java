package me.vyashemang;

import me.vyashemang.decorator.CompressionDecorator;
import me.vyashemang.decorator.EncryptionDecorator;
import me.vyashemang.text.PlainText;
import me.vyashemang.text.Text;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Text text = new CompressionDecorator(new EncryptionDecorator(new PlainText("sample text")));
        System.out.println(text.getProcessedText());
    }
}
