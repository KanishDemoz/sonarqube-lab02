package main.java.com.example;

import java.util.logging.Logger;

public class App {

    private static final Logger LOGGER = Logger.getLogger(App.class.getName());

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        if (LOGGER.isLoggable(java.util.logging.Level.INFO)) {
            LOGGER.info(String.valueOf(calc.calculate(10, 5, "add-again")));
        }

        UserService service = new UserService();
        service.findUser("admin");
        service.deleteUser("admin");
    }
}