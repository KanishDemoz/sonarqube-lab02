package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {

    // Best practice: one logger per class, static & final
    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) throws Exception {
        Calculator calc = new Calculator();

        // Instead of System.out.println(...)
        int result = calc.calculate(10, 5, Calculator.Operation.ADD);
        
        logger.info("Calculation result: {}", result);
        // or logger.debug(...) if it's only for development

        UserService service = new UserService();
        service.findUser("admin");
        service.deleteUser("admin"); // NEW dangerous call

        // Optional: log the dangerous action
        logger.warn("Deleted user: admin – make sure this is intended!");
    }
}