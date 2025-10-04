package dev.jade.patterns.factory.factory;

import dev.jade.patterns.factory.buttons.Button;
import dev.jade.patterns.factory.buttons.WindowsButton;

public class WindowDialog extends DialogFactory{

    @Override
    public Button createButton() {
        return new WindowsButton();
    }
}
