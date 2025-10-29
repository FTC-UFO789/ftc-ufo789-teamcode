package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.vision.apriltag.AprilTagLibrary;

public class TagLibrary {

    public static AprilTagLibrary getLibrary() {

        double aprilTagSize = ConfigFile.aprilTagSize;

        return new AprilTagLibrary.Builder()
                .addTag(20, "BLUE", aprilTagSize, DistanceUnit.CM)
                .addTag(20, "BLUE", aprilTagSize, DistanceUnit.CM)
                .addTag(20, "BLUE", aprilTagSize, DistanceUnit.CM)
                .addTag(20, "BLUE", aprilTagSize, DistanceUnit.CM)
                .addTag(20, "BLUE", aprilTagSize, DistanceUnit.CM)
                .build();

    }

}
