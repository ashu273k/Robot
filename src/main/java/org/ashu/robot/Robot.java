package org.ashu.robot;

import org.ashu.robot.components.AIchip;
import org.ashu.robot.components.Motor;
import org.ashu.robot.components.Sensor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Robot {

    @Autowired
    private Sensor sensor;
    @Autowired
    private Motor motor;
    @Autowired
    private AIchip aichip;



    public void start() {
        System.out.println("Robot is active 🤖");
        sensor.scan();
        motor.move();
        aichip.process();

    }
}