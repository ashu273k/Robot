package org.ashu.robot.components;

import org.springframework.stereotype.Component;

@Component
public class Sensor {
    public void scan() {
        System.out.println("Sensor scanning environment...");
    }
}