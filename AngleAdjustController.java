package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class AngleAdjustController {

    public static double angle;
    private ServoManager servo;
    private int angleAdjust = ConfigFile.angleAdjust;

    public void init(HardwareMap hardwareMap) {
        Servo servoName = hardwareMap.get(Servo.class, ConfigFile.angleAdjustServoName); // get the servo name and pass the servo name that we want from the config file
        servo = new ServoManager(servoName); // create the servo using the servo manager class that we wrote

        servo.setServoPosition(angleAdjust); // set servo position to zero
    }

    public void updatePosition(double range) {

        if (range < 0)                                                               // if no tag is found (range = -1) then set it to default position
            servo.setServoPosition(ConfigFile.defaultShooterServoAngle+angleAdjust); // set to default pos (45 deg) and then add the angle adjustment to it (20 deg)
        else {

            angle = range*0.0714;               // 5064 mm for the longest distance, 420 cm = 30 deg
            servo.setServoPosition((int)angle); // convert angle to an int and pass it to the servo so it turns

        }

    }

}
