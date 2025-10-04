package dev.jade.patterns.factory.factory;

import org.junit.jupiter.api.Test;

class DialogFactoryTest {

    private DialogFactory dialogFactory;

    @Test
    void testHtmlDialog(){
        dialogFactory = new HtmlDialog();
        runRender();
    }

    @Test
    void testWindowDialog(){
        dialogFactory = new WindowDialog();
        runRender();
    }

   private void runRender(){
        dialogFactory.renderDialogWindow();
   }
}