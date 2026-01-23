package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {

    private static final Logger logger =
            LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {

        Calculator calc = new Calculator();
        logger.info("Result: {}", calc.calculate(10, 5, "add-again"));

        UserService service = new UserService();
        try {
            service.deleteUser("admin");
        } catch (Exception e) {
            logger.error("Error deleting user", e);
        }
    }
}
