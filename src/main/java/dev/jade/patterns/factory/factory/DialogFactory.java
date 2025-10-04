package dev.jade.patterns.factory.factory;


import dev.jade.patterns.factory.buttons.Button;

public abstract class DialogFactory {

    public void renderDialogWindow(){
        Button okButton = createButton();
        okButton.render();
    }

    public abstract Button createButton();
}
