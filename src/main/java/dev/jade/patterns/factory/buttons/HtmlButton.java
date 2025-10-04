package dev.jade.patterns.factory.buttons;

public class HtmlButton implements Button{

    @Override
    public void render() {
        System.out.println(
                "<button>Html</button>"
        );
        onClick();
    }

    @Override
    public void onClick() {
        System.out.println("Html Button --- Onclick");
    }
}
