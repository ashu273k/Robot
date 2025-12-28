package org.ashu.robot;

import org.ashu.robot.components.AIchip;
import org.ashu.robot.components.Motor;
import org.ashu.robot.components.Sensor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class Main {
    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(Main.class, args);

        Robot robot = context.getBean(Robot.class);
        robot.start();
    }
}