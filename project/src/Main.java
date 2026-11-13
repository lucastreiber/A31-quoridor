import controller.Controller;
import model.AppModel;
import model.Step;
import view.MainWindow;

public class Main {

    public static void main(String[] args) {

        AppModel myApp = new AppModel();
        Controller myController = new Controller(myApp);
        MainWindow myWindow = new MainWindow(myApp, myController);

        myApp.addObserver(myWindow);
        // We display the first screen
        myApp.setStep(Step.CONFIG);
    }
}
