package controller;
import view.View;

public class Main {
    public static void main(String[] args) throws Exception{
        javax.swing.UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        ControllerForView.getInstance().openMainWindow();
    }
}
