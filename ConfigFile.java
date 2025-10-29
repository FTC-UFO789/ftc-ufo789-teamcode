package org.firstinspires.ftc.teamcode;

public class ConfigFile {

    //------------<teleop>------------------------------------//

    public static final String teleopWebcamNameInConfig = "Webcam 1";
    public static final String autoWebcamNameInConfig = "Webcam 2";
    public static final String servo1NameInConfig = "ShooterServo 1";

    public static final double aprilTagSize = 16.0; // size in cm, edges of the actual qr code itself not the white outline
    public static final double rangeMultiplier = 2.95;

    public static final double servoRangeMin = 0.0; // the minimum amount the servo can travel to
    public static final double servoRangeMax = 1.0; // the maximum amount the servo can travel to

    public static final String leftMotorName = "left_drive"; // left motor name in driver hub config
    public static final String rightMotorName = "right_drive"; // right motor name in driver hub config
    public static final double friction = 0.2; // how fast it stops
    public static final double turnScale = 0.75; // how fast it turns
    public static final double accelerationRate = 0.1; // how fast the robot accelerates
    public static final double sensitivity = 3.0; // The higher the slower it goes
    public static final double maxSpeed = 1.0;
    public static final double deadZone = 0.1;

    public static final String angleAdjustServoName = "AngleAdjuster";
    public static final int angleAdjust = 20;
    public static final int defaultShooterServoAngle = 45;

    public static final String kickShooterServoName = "ShooterBlockerServo";
    public static final int kickPosition = 90;
    public static final double kickDuration = 0.5;

    public static final String shooterMotorName1 = "shooter1";
    public static final String shooterMotorName2 = "shooter2";

    //-------------<auto>----------------------------//

    public static final double TICKS_PER_MOTOR_REV = 1440;
    public static final double GEAR_RATIO = 0.5;
    public static final double WHEEL_CIRCUMFERENCE = 12.57;
    public static final double AUTO_MAX_SPEED = 0.7;
    public static final double WHEEL_BASE_WIDTH = 13;

}
