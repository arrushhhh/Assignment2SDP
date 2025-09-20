package gui.console;

import gui.Button;

public class ConsoleButton implements Button {
    private final String label;

    public ConsoleButton(String label) {
        this.label = label;
    }

    @Override
    public void render() {
        System.out.println("[ConsoleButoon]" + label +
                "(rendered in console");
    }
}
