package org.firstinspires.ftc.teamcode;

import android.graphics.Bitmap;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.Orientation;

public class RobotController {

    private DcMotor leftMotor;
    private DcMotor rightMotor;
    private com.qualcomm.robotcore.hardware.Gamepad gamepad;

    private double accelerationL;
    private double accelerationR;
    private double velocityL = 0.0;
    private double velocityR = 0.0;
    private double friction = ConfigFile.friction;
    double accelerationRate = ConfigFile.accelerationRate;
    double turnScale = ConfigFile.turnScale;

    private int ticksPerWheelRev;
    private int ticksPerInch;
    private double maxSpeed = 0.7;
    private BNO055IMU imu;
    private Orientation angles;
    private double lastHeading = 0;
    private double globalAngle = 0;
    private double turnCircumference;

    public void init(HardwareMap hardwareMap, com.qualcomm.robotcore.hardware.Gamepad gamepad1) {
        leftMotor = hardwareMap.get(DcMotor.class, ConfigFile.leftMotorName);       // Get the left motor, with the name in the driver hub config
        rightMotor = hardwareMap.get(DcMotor.class, ConfigFile.rightMotorName);     // Get the right motor, with the name in the driver hub config

        gamepad = gamepad1; // set gamepad

        leftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);       // Set so that the motor runs using encoder
        rightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);      // Does the same thing
        leftMotor.setDirection(DcMotorSimple.Direction.REVERSE);    // reverse the left Motor
    }

    public void updateRobotPosition() {

        accelerationL = 0.0;
        accelerationR = 0.0;

        double forward = -gamepad.right_stick_y/ConfigFile.sensitivity;             // Use right stick as forward / backward and divide it by sensitivity to help with ease of controlling
        double turn = -(gamepad.left_stick_x * turnScale)/ConfigFile.sensitivity;   // Use left stick and multiply it by turn rate and then divide it by sensitivity

        double targetVelocityL = forward - turn;        // Sets the target velocity for left motor
        double targetVelocityR = forward + turn;        // Sets the target velocity for right motor

        velocityL += (targetVelocityL - velocityL) * accelerationRate;      // increase the velocity of the robot, if further from the target velocity then accelerate faster if not then slower
        velocityR += (targetVelocityR - velocityR) * accelerationRate;      // do the same as the line above just for the right motor

        //-------------------<decelerate if no input is being detected>---------------------------------------//

        if (Math.abs(gamepad.right_stick_y) < ConfigFile.deadZone && Math.abs(gamepad.left_stick_x) < ConfigFile.deadZone) { // check for no input and add a slight deadzone
            if (Math.abs(velocityL) > friction) velocityL -= Math.signum(velocityL)*friction*2; // check if velocity more than fric if so then get the velocity sign (- +) and multiply fric with it
                                                                                                // then multiply by 2
            else velocityL = 0;                                                                 // if left velocity less than friction then set it to 0

            // do the same as code states above
            if (Math.abs(velocityR) > friction) velocityR -= Math.signum(velocityR) * friction*2;
            else velocityR = 0;
        }

        velocityL = Math.max(-ConfigFile.maxSpeed, Math.min(ConfigFile.maxSpeed, velocityL)); // figure out the velocity for the velocities, clamp to max speed (both backwards and forwards)
        velocityR = Math.max(-ConfigFile.maxSpeed, Math.min(ConfigFile.maxSpeed, velocityR)); // same as above but just with the other motor

        setPowers(velocityL,velocityR);

    }

    public void setPowers(double leftPower, double rightPower) {

        // find out which side is delivering more power

        double largest = 1.0;
        largest = Math.max(largest,Math.abs(leftPower));
        largest = Math.max(largest,Math.abs(rightPower));

        // set that side to max and the other side to its power / largest

        leftMotor.setPower(leftPower / largest);
        rightMotor.setPower(rightPower / largest);

    }

    public void autoInit(HardwareMap hardwareMap) {

        // calculate the ticks for each mode
        this.ticksPerWheelRev = (int)(ConfigFile.TICKS_PER_MOTOR_REV * ConfigFile.GEAR_RATIO);
        this.ticksPerInch = (int)(ticksPerWheelRev/ConfigFile.WHEEL_CIRCUMFERENCE);

        this.turnCircumference = 3.14 * ConfigFile.WHEEL_BASE_WIDTH;

        // motor init
        leftMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        // init the imu (internet mesurment unit)
        BNO055IMU.Parameters parameters = new BNO055IMU.Parameters();
        parameters.mode = BNO055IMU.SensorMode.IMU; // gyro + accel only
        parameters.angleUnit = BNO055IMU.AngleUnit.DEGREES;
        parameters.accelUnit = BNO055IMU.AccelUnit.METERS_PERSEC_PERSEC;
        parameters.loggingEnabled = false;

        // Get imu from hardware map
        imu = hardwareMap.get(BNO055IMU.class, "imu");
        imu.initialize(parameters);



    }

    public void getHeading() {

        double currentHeading = imu.getAngularOrientation().firstAngle;
        double delta = currentHeading - lastHeading;

        if (delta < -180) delta += 360;
        else if (delta > 180) delta -= 360;

        this.globalAngle += delta;
        this.lastHeading = currentHeading;

    }

    public void moveForward(int distance) {

        leftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftMotor.setTargetPosition(distance * this.ticksPerInch);
        rightMotor.setTargetPosition(distance * this.ticksPerInch);

        leftMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        leftMotor.setPower(ConfigFile.AUTO_MAX_SPEED);
        rightMotor.setPower(ConfigFile.AUTO_MAX_SPEED);

        while (leftMotor.isBusy() || rightMotor.isBusy()) {}

        leftMotor.setPower(0);
        rightMotor.setPower(0);

    }

    public void turnDegrees(int degrees) {

        double arc_length = ((double)degrees / 360.0) * turnCircumference;
        int turn_ticks = (int)(arc_length * ticksPerInch);

        leftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftMotor.setTargetPosition(turn_ticks);
        rightMotor.setPower(-turn_ticks);

        leftMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        leftMotor.setPower(ConfigFile.AUTO_MAX_SPEED);
        rightMotor.setPower(ConfigFile.AUTO_MAX_SPEED);

        while (leftMotor.isBusy() && rightMotor.isBusy()) {}

        leftMotor.setPower(0);
        rightMotor.setPower(0);

    }

}
