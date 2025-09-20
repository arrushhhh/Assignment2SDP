package gui.swing;

import gui.Button;

public class SwingButton implements Button{
    private final String label;

    public SwingButton(String label) {
        this.label = label;
    }

    @Override
    public void render() {
        System.out.println("[SwingButton] Rendering Sing button:" + label);
    }
}
