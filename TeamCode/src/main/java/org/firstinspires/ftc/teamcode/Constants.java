package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.geometry.Pose2d;
import com.arcrobotics.ftclib.geometry.Rotation2d;
import com.arcrobotics.ftclib.geometry.Translation2d;

public class Constants {

    public static Translation2d robotPos = new Translation2d(-6,-6);

    public static Pose2d startingPose = new Pose2d(
        new Translation2d(),
        new Rotation2d()
    );


    public static double ff = 0.95;

    public static Rotation2d robotRotation = new Rotation2d();

    public static Translation2d cellPos = new Translation2d(0,0);

    public static double cellHeight = 4.9; //feet;
    //1.35 meters //1.5 meters
    public static double turretCPR = 24 * 3.33 * 5.23 * 5.23;

    public static double turretOffset = 0; // degrees


    public static double limelightAngle = 70; //deg

    public static double turretLimit = Math.PI * 2;

    public static double turretMin = 0;

    public static double turretMax = Math.PI * 2 * 0.5;

    public enum TurretRunMode
    {
        LIMELIGHT_MODE,
        RESET_MODE,
        ODOMETRY_MODE
    }
}
