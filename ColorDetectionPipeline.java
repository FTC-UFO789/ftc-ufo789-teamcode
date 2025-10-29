package org.firstinspires.ftc.teamcode;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Scalar;
import org.opencv.imgproc.Imgproc;
import org.openftc.easyopencv.OpenCvPipeline;

public class ColorDetectionPipeline extends OpenCvPipeline {

    public String detectedColor = "None";

    @Override
    public Mat processFrame(Mat input) {

        // Convert to HSV for better color filtering ( hue, saturation, value)
        Mat hsv = new Mat();
        Imgproc.cvtColor(input,hsv,Imgproc.COLOR_RGB2HSV);

        // Define color ranges (needs tuning)
        Scalar lowerRed = new Scalar(0,100,100);
        Scalar upperRed = new Scalar(10,255,255);

        Scalar lowerBlue = new Scalar(100,150,0);
        Scalar upperBlue = new Scalar(140,255,255);

        // Create the masks
        Mat redMask = new Mat();
        Mat blueMask = new Mat();

        Core.inRange(hsv,lowerRed,upperRed,redMask);
        Core.inRange(hsv,lowerBlue,upperBlue,blueMask);

        // Count non-zero pixels (how much color exists)
        double redPixels = Core.countNonZero(redMask);
        double bluePixels = Core.countNonZero(blueMask);

        // Calculate dominant color
        if      (redPixels > bluePixels && redPixels > 500) detectedColor = "Red";   // check if theres more red pixels on the screen than blue and if theres more than 500 pixels
                                                                                     // if so then set the detected color to red
        else if (bluePixels > redPixels && bluePixels > 500) detectedColor = "Blue"; // does the same thing as the above code
        else    detectedColor = "None";                                              // if none is detected then set default to none

        //--------<Destroy everything we created>----------------//
        hsv.release();
        redMask.release();
        blueMask.release();

        // return original input
        return input;

    }

}
