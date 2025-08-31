package view;

public class View  implements IView{

    private static View instance = null;

    protected MainWindow mainWindow = null;

    private View() {
    }

    public void openMainWindow() {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                if (mainWindow == null)
                    mainWindow = new MainWindow();
                mainWindow.setVisible(true);
            }
        });
    }

    public static IView getInstance() {
        if (instance == null)
            instance = new View();
        return instance;
    }
}
