package dev.jade.patterns.factory.factory;

import dev.jade.patterns.factory.buttons.Button;
import dev.jade.patterns.factory.buttons.HtmlButton;

public class HtmlDialog extends DialogFactory{

    @Override
    public Button createButton() {
        return new HtmlButton();
    }
}
