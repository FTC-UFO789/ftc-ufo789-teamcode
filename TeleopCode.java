package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;


@TeleOp(name = "TeleopCode", group = "Test")
public class TeleopCode extends OpMode {

    private AprilTagProcessor aprilTagProcessor;
    private VisionPortal visionPortal;
    private WebcamName webcamName;
    private VisionProcessing visionProcessor;
    private RobotController robotController;
    private ShootingController shootingController;
    private AngleAdjustController angleAdjustServo;

    @Override
    public void init() {

        // builds the webcam name
        webcamName = hardwareMap.get(WebcamName.class, ConfigFile.teleopWebcamNameInConfig);

        // creates the april tag processor
        aprilTagProcessor = new AprilTagProcessor.Builder()
                .setTagLibrary(TagLibrary.getLibrary()) // sets the tag library to our own custom library
                .build();

        // builds the vision portal
        visionPortal = new VisionPortal.Builder()
                .setCamera(webcamName)
                .addProcessor(aprilTagProcessor)
                .enableLiveView(true)
                .build();

        visionProcessor = new VisionProcessing(visionPortal, aprilTagProcessor); // starts looking for april tags

        //----------<Initializes everything>---------------//

        robotController = new RobotController();
        robotController.init(hardwareMap, gamepad1);

        angleAdjustServo = new AngleAdjustController();
        angleAdjustServo.init(hardwareMap);

        shootingController = new ShootingController();
        shootingController.init(hardwareMap, gamepad1);

        //----------------<display the text to indicate the finishing of init>------------------------//
        telemetry.addLine("Init complete, press start to continue");
        telemetry.update();

    }

    // ## OPTIONAL ##
    // prints the message starting program to driver hub
    @Override
    public void start() {
        telemetry.addLine("starting program...");
        telemetry.update();
    }

    @Override
    public void loop() {

        //------------------------<update processes>--------------------------//
        visionProcessor.updateTelemetry(telemetry);                             // updates the telemetry data on driver hub dash to show the detected april tags
        angleAdjustServo.updatePosition(visionProcessor.getRange(24)); // gets the range from the camera to a certain target in this case, 24
        robotController.updateRobotPosition();                                  // checks for driver input and then moves accordingly
        shootingController.update();                                            // checks for driver input and runs the shooting sequence

    }

    @Override
    public void stop() {

        //--------------<closes the vision portal to save resources>-------------------//
        visionPortal.close();

        telemetry.addLine("Program ended");
        telemetry.update();

    }

}
