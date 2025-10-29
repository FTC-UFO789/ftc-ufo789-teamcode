package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.ArrayList;
import java.util.List;

public class VisionProcessing {

    //--------<Create class varaibles>-----------------//

    private VisionPortal visionPortal;
    private AprilTagProcessor aprilTagProcessor;
    private ArrayList<AprilTagDetection> tagIds = new ArrayList<AprilTagDetection>();

    //---------------<init code>----------------------//
    public VisionProcessing(VisionPortal portal, AprilTagProcessor processor) {
        this.visionPortal = portal;
        this.aprilTagProcessor = processor;
    }

    //--------------<gets called every frame>-------//
    public void updateTelemetry(org.firstinspires.ftc.robotcore.external.Telemetry telemetry) {

        // Puts all detections that the camera can see into a list
        List<AprilTagDetection> detected = aprilTagProcessor.getDetections();

        if (detected.isEmpty()) { // Check if list is empty
            telemetry.addLine("No tags detected"); // If its empty then print no tags detected to terminal
        } else {
            tagIds.clear(); // Refresh the detected tagIds every frame
            for (AprilTagDetection tag : detected) { // Loop through each tags from the detections
                telemetry.addData("ID", tag.id);
                if (tag.ftcPose != null) { // check for a valid tag pos

                    tagIds.add(tag); // add the current tag to tag IDS

                    //------------<print telemetry data>--------------------//
                    telemetry.addData("Range  (cm)", tag.ftcPose.range * ConfigFile.rangeMultiplier);
                    telemetry.addData("X      (in)", tag.ftcPose.x);
                    telemetry.addData("Y      (in)", tag.ftcPose.y);
                    telemetry.addData("H     (deg)", tag.ftcPose.bearing);
                    telemetry.addData("V     (deg)", tag.ftcPose.elevation);
                } else {
                    telemetry.addLine("No pose data");
                }
            }
        }
        telemetry.update();
    }

    // function to get the current range of the robot from the target tag (21,22,23)
    public double getRange(int target) { // takes 1 parameter (target) which is the tag were looking for
        for (AprilTagDetection tag : tagIds) // loop through each detected tag
            if (tag.id == target) return tag.ftcPose.range * ConfigFile.rangeMultiplier; // check if the tag were scanning is the target, if so the return the range and multiply it by the multiplier
        return -1.0; // if none found then return -1
    }

}
