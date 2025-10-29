package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ShootingController {

    private DcMotor shooterMotor1;
    private DcMotor shooterMotor2;

    private ShootingServo shootingServo;
    private com.qualcomm.robotcore.hardware.Gamepad gamepad;

    private boolean debounce = false; // create a debound variable to prevent rapid and multiple kicks

    public void init(HardwareMap hardwareMap, com.qualcomm.robotcore.hardware.Gamepad gamepad1) {

        //------------------------<Init the hardware>-------------------------//
        shooterMotor1 = hardwareMap.get(DcMotor.class, ConfigFile.shooterMotorName1);
        shooterMotor2 = hardwareMap.get(DcMotor.class, ConfigFile.shooterMotorName2);

        // Create a shooting servo instance for pushing the ball into the launchers
        shootingServo = new ShootingServo();
        shootingServo.init(hardwareMap);

        // Set the gamepad to gamepad1
        gamepad = gamepad1;

        // Set the motor modes
        shooterMotor1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooterMotor2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        // Set first motor to reverse since it has to go opposite ways
        shooterMotor1.setDirection(DcMotorSimple.Direction.REVERSE);

    }

    public void update() {

        // when right bumper is activated
        if (gamepad.right_bumper) {
            // set both motors powers to max speed
            shooterMotor1.setPower(100.0);
            shooterMotor2.setPower(100.0);

            // if the debounce is false then kick the shooting servo and set db to true
            if (!debounce) {
                shootingServo.kick();
                debounce = true;
            }

        }
        // when right bumper is NOT activated
        else {
            // stop both motors and set db to false
            stop();
            debounce = false;
        }

    }

    // sets both motors powers to 0
    public void stop() {
        shooterMotor1.setPower(0.0);
        shooterMotor2.setPower(0.0);
    }

}
