package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.robot.Robot;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.openftc.easyopencv.OpenCvCamera;
import org.openftc.easyopencv.OpenCvCameraFactory;
import org.openftc.easyopencv.OpenCvCameraRotation;

import org.firstinspires.ftc.teamcode.RobotController;

@Autonomous(name = "Auto code",group = "Test")
public class AutoCode extends LinearOpMode {

    private RobotController robotController;

    @Override
    public void runOpMode() throws InterruptedException {

        //-------------------<init>-----------------------//

        robotController = new RobotController();
        robotController.autoInit(hardwareMap);

        WebcamName webcamName = hardwareMap.get(WebcamName.class, ConfigFile.autoWebcamNameInConfig);
        OpenCvCamera camera = OpenCvCameraFactory.getInstance().createWebcam(webcamName);

        ColorDetectionPipeline pipeline = new ColorDetectionPipeline();

        camera.openCameraDeviceAsync( new OpenCvCamera.AsyncCameraOpenListener() {
            @Override
            public void onOpened() { camera.startStreaming(640,480, OpenCvCameraRotation.UPRIGHT); }

            @Override
            public void onError(int errorCode) {};

        } );

        waitForStart();

        robotController.moveForward(12);
        robotController.turnDegrees(90);

        while(opModeIsActive()) {
            telemetry.addData("Detected color", pipeline.detectedColor);
            telemetry.update();
        }

    }

}
