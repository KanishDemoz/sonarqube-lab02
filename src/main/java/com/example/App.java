package main.java.com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {

    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {

        try {
            Calculator calc = new Calculator();
            int result = calc.calculate(10, 5, "add-again");
            logger.info("Calculation result: {}", result);

            UserService service = new UserService();

            service.findUser("admin");

            // ⚠️ Dangerous operation — log clearly
            logger.warn("Attempting to delete user: {}", "admin");
            service.deleteUser("admin");

        } catch (Exception e) {
            logger.error("Application failed to execute", e);
        }
    }
}
