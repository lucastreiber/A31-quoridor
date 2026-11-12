import controller.Controller;
import view.ConfigScreen;

public class Main {

    public static void main(String[] args) {

        Controller controller = new Controller();
        ConfigScreen configScreen = new ConfigScreen(controller);
        controller.showConfigScreen();
    }
}
