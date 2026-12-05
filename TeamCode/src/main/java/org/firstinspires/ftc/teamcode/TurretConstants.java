package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.geometry.Pose2d;
import com.arcrobotics.ftclib.geometry.Rotation2d;
import com.arcrobotics.ftclib.geometry.Translation2d;

public class TurretConstants {

    public static Translation2d robotPos = new Translation2d(-6,-6);

    public static Pose2d startingPose = new Pose2d(
        new Translation2d(),
        new Rotation2d(90)
    );

    public static int[] cellIDs_R1 =  {30, 31, 32, 33};
    public static int[] cellIDs_R2 =  {34, 35, 36, 37};
    public static int[] cellIDs_B1 =  {38, 39, 40, 41};
    public static int[] cellIDs_B2 =  {42, 43, 44, 45};

    //AprilTag ID’s 30, 31, 32, 33 on the red CELL on the side of the FIELD opposite of the audience.
    //AprilTag ID’s 34, 35, 36, 37 on the red CELL on the audience side.
    //AprilTag ID’s 38, 39, 40, 41 on the blue CELL on the audience side.
    //AprilTag ID’s 42, 43, 44, 45 on the blue CELL on the side of the FIELD opposite of the audience.
    //audience is -y
    public static Translation2d R1_up = new Translation2d(-1, 1);
    public static Translation2d R2_up = new Translation2d(-1, -1);
    public static Translation2d B1_up = new Translation2d(1, -1);
    public static Translation2d B2_up = new Translation2d(1, 1);

    public static double servoOffset = 0;

    public static double hoodAngleOffset = Math.PI / 7;


    public static double ff = 0.95;

    public static Rotation2d robotRotation = new Rotation2d();

    public static Translation2d cellPos = new Translation2d(0,0);

    public static double cellHeight = 4.9; //feet;
    //1.35 meters //1.5 meters
    public static double turretCPR = 28 * 3.33 * 5.23 * 5.23;

    public static double turretOffset = 0; // radians


    public static double limelightAngle = 70; //deg

    public static double turretLimit = Math.PI * 2;

    public static double turretMin = 0;

    public static double turretMax = Math.PI * 2;
    public static double deadwheelCircumf = 1; //in

    public enum TurretRunMode
    {
        LIMELIGHT_MODE,
        RESET_MODE,
        ODOMETRY_MODE
    }
}
