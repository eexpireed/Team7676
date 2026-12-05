package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.Encoder;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.revhub.localizers.RevHubIMU;
import com.pedropathing.revhub.localizers.TwoWheelConfig;
import com.pedropathing.revhub.localizers.TwoWheelLocalizer;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {
    public static Follower create(HardwareMap h) {
        return new Follower(
                new TwoWheelLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }

    public static TwoWheelConfig localizerConfig = new TwoWheelConfig(c -> {
        c.xPodName.set("back_right_drive");
        c.yPodName.set("back_left_drive");
        c.imuName.set("imu");
        c.xPodOffset.set(-2.375);
        c.yPodOffset.set(-5.75);
        c.forwardTicksToInches.set(0.002941595240475261);
        c.strafeTicksToInches.set(0.002958507365); //0.00291764965 0.00299936508
        c.xPodDirection.set(Encoder.REVERSE);
        c.yPodDirection.set(Encoder.FORWARD);
        c.imu.set(new RevHubIMU(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.FORWARD,
                RevHubOrientationOnRobot.UsbFacingDirection.RIGHT
        )));
    });

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("front_right_drive");
        c.frontRightName.set("front_left_drive");
        c.backLeftName.set("back_right_drive");
        c.backRightName.set("back_left_drive");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.manualBrakeMode.set(true);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.36951000988890315);
                Controller secondaryTranslationalForward = Controller.proportional(0.13652407516464285);
                Controller primaryTranslationalLateral = Controller.proportional(4.238888235562555);
                Controller secondaryTranslationalLateral = Controller.proportional(1.5661559378606753);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.02044877681997261));
                c.brake.set(Controller.proportionalFeedforward(0.01738146029697672));

                c.headingFeedback.set(Controller.proportional(3.1530213072664433));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.07074384250343148, -0.006146139473172753));

                c.linearBrakeCoefficients.set(Matrix.diag(0.044431298857506824, 0.04177720657220553));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.002457583303819694, 0.0014313836601796879));

                c.maxAchievableForwardVelocity.set(56.768509650469014);
                c.maxAchievableStrafeVelocity.set(45.10119891118161);
                c.naturalForwardDeceleration.set(77.59691366326469);
                c.naturalStrafeDeceleration.set(83.05188603866111);
            }
    );



    /*public static TwoWheelConfig localizerConfig = new TwoWheelConfig(c -> {
        c.xPodName.set("back_right_drive");
        c.yPodName.set("back_left_drive");
        c.imuName.set("imu");
        c.xPodOffset.set(-5.7219007969569375);
        c.yPodOffset.set(120.10057409498891);
        c.forwardTicksToInches.set(0.002995410327545498);
        c.strafeTicksToInches.set(0.0029073707166015917); //added one 0 0.00525973675689371     0.0031067871182 .0029466149823
        c.xPodDirection.set(Encoder.REVERSE);
        c.yPodDirection.set(Encoder.FORWARD);
        c.imu.set(new RevHubIMU(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.FORWARD,
                RevHubOrientationOnRobot.UsbFacingDirection.RIGHT
        )));
    });

    /*public static TwoWheelConfig localizerConfig = new TwoWheelConfig(c -> {
        c.xPodName.set("back_right_drive");
        c.yPodName.set("back_left_drive");
        c.imuName.set("imu");
        c.xPodOffset.set(-13.875487360531553);
        c.yPodOffset.set(-3222.176261681188);
        c.forwardTicksToInches.set(3.0715772358410787);
        c.strafeTicksToInches.set(0.0029073707166015917);
        c.xPodDirection.set(Encoder.FORWARD);
        c.yPodDirection.set(Encoder.FORWARD);
        c.imu.set(new RevHubIMU(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.FORWARD,
                RevHubOrientationOnRobot.UsbFacingDirection.RIGHT
        )));
    });*/
}