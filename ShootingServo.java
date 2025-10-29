package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

public class ShootingServo {

    private ServoManager servo;                         // the thing that actually controls the kick
    private ElapsedTime kickTimer = new ElapsedTime();  // start a new timer
    private boolean isKicking = false;                  // flag for if the robot is kicking

    private int defaultPosition = 90;                   // resting position for the servo

    public void init(HardwareMap hardwareMap) {
        Servo servoName = hardwareMap.get(Servo.class, ConfigFile.kickShooterServoName); // creates a servo object from the servos name in config
        this.servo = new ServoManager(servoName);                                        // creates a new servo manager

        servo.setServoPosition(defaultPosition);                                         // resets the servo to the default position
    }


    /*
    * triggers a kicking motion, this moves servo to kick position (push the ball into the shooter motors)
    * automatically returns after a short delay
    * */
    public void kick() {
        if (!isKicking) { // check if its mid motion, if its not the proceed
            servo.setServoPosition(defaultPosition+ConfigFile.kickPosition);
            kickTimer.reset();
            isKicking = true;
        }
    }

    /*
    * Should be called every loop
    * Returns the servo to the default position after kick duration secodns
    * */
    public void update() {
        if (isKicking && kickTimer.seconds() > ConfigFile.kickDuration) { // checks if kick duration time has elapsed
            servo.setServoPosition(defaultPosition);                      // resets the servo to the default position
            isKicking = false;                                            // stops kicking
        }
    }

}
