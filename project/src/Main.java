import controller.Controller;
import view.MainWindow;

public class Main {

    public static void main(String[] args) {

        Controller myController = new Controller();
        MainWindow myWindow = new MainWindow(myController);
        myController.setWindow(myWindow);
    }
}
