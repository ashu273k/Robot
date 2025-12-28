package org.ashu.robot.components;

import org.springframework.stereotype.Component;

@Component
public class Motor {
    public void move() {
        System.out.println("Motor moving...");
    }
}