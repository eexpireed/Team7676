/* Copyright (c) 2025 FIRST. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted (subject to the limitations in the disclaimer below) provided that
 * the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this list
 * of conditions and the following disclaimer.
 *
 * Redistributions in binary form must reproduce the above copyright notice, this
 * list of conditions and the following disclaimer in the documentation and/or
 * other materials provided with the distribution.
 *
 * Neither the name of FIRST nor the names of its contributors may be used to endorse or
 * promote products derived from this software without specific prior written permission.
 *
 * NO EXPRESS OR IMPLIED LICENSES TO ANY PARTY'S PATENT RIGHTS ARE GRANTED BY THIS
 * LICENSE. THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.drivebase.MecanumDrive;
import com.arcrobotics.ftclib.geometry.Rotation2d;
import com.arcrobotics.ftclib.geometry.Translation2d;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.arcrobotics.ftclib.kinematics.HolonomicOdometry;
import com.arcrobotics.ftclib.kinematics.Odometry;
import com.pedropathing.math.Pose;
import com.pedropathing.revhub.localizers.TwoWheelLocalizer;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.pedro.Constants;

/*
 * This OpMode illustrates how to program your robot to drive field relative.  This means
 * that the robot drives the direction you push the joystick regardless of the current orientation
 * of the robot.
 *
 * This OpMode assumes that you have four mecanum wheels each on its own motor named:
 *   front_left_motor, front_right_motor, back_left_motor, back_right_motor
 *
 *   and that the left motors are flipped such that when they turn clockwise the wheel moves backwards
 *
 * Use Android Studio to Copy this Class, and Paste it into your team's code folder with a new name.
 * Remove or comment out the @Disabled line to add this OpMode to the Driver Station OpMode list
 *
 */
//@TeleOp(name = "Robot: Field Relative Mecanum Drive", group = "Robot")
//Disabled
public class Drive {
    // This declares the four motors needed
    private Motor frontLeftDrive;
    private Motor frontRightDrive;
    private Motor backLeftDrive;
    private Motor backRightDrive;
    private DcMotor horizontalEncoder;
    public MecanumDrive mecanumDrive;


    TwoWheelLocalizer localizer;
    Telemetry telemetry;

    // This declares the IMU needed to get the current direction the robot is facing
    IMU imu;


    public void init(HardwareMap hMap, Telemetry telemetry) {
        frontLeftDrive = new Motor(hMap, "front_left_drive", Motor.GoBILDA.RPM_1620);
        frontRightDrive = new Motor(hMap, "front_right_drive", Motor.GoBILDA.RPM_1620);
        backLeftDrive = new Motor(hMap, "back_left_drive", Motor.GoBILDA.RPM_1620);
        backRightDrive = new Motor(hMap, "back_right_drive", Motor.GoBILDA.RPM_1620);

        mecanumDrive = new MecanumDrive(
                frontLeftDrive,
                frontRightDrive,
                backLeftDrive,
                backRightDrive
        );

        this.telemetry = telemetry;
        imu = hMap.get(IMU.class, "imu");

        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.FORWARD,
                RevHubOrientationOnRobot.UsbFacingDirection.RIGHT));
        // Without this, the REV Hub's orientation is assumed to be logo up / USB forward
        imu.initialize(parameters);

        //horizontalEncoder = hMap.get(DcMotor.class, "horizontalEncoder");
        // 0 horizontal
        // 1 vertical

        // We set the left motors in reverse which is needed for drive trains where the left
        // motors are opposite to the right ones.
        //backRightDrive.setDirection(DcMotor.Direction.REVERSE);
        //frontRightDrive.setDirection(DcMotor.Direction.REVERSE);

        // This uses RUN_USING_ENCODER to be more accurate. If you don't have the encoder
        // wires, you should remove these
        //frontLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        //frontRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        //backLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        //backRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        localizer = new TwoWheelLocalizer(hMap, Constants.localizerConfig);

        //odometry = new HolonomicOdometry(() -> frontLeftDrive.getCurrentPosition(), () -> frontLeftDrive.getCurrentPosition(), () -> frontRightDrive.getCurrentPosition(), 13.5, 5);
        localizer.reset();
        localizer.setPose(new Pose(-72+9, -72+9)); //units are in inches

    }

    public void move(double forward, double right, double rotate) {
        // This calculates the power needed for each wheel based on the amount of forward,
        // strafe right, and rotate
        mecanumDrive.driveFieldCentric(right, forward, rotate, imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES));
    }

    public void oldMove(double forward, double right, double rotate) {
        // This calculates the power needed for each wheel based on the amount of forward,
        // strafe right, and rotate
        mecanumDrive.driveFieldCentric(right, forward, rotate, imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES));
        double frontLeftPower = forward + right + rotate;
        double frontRightPower = forward - right - rotate;
        double backRightPower = forward + right - rotate;
        double backLeftPower = forward - right + rotate;

        double maxPower = 1.0;
        double maxSpeed = 1.0;  // make this slower for outreaches

        // This is needed to make sure we don't pass > 1.0 to any wheel
        // It allows us to keep all of the motors in proportion to what they should
        // be and not get clipped
        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));

        // We multiply by maxSpeed so that it can be set lower for outreaches
        // When a young child is driving the robot, we may not want to allow full
        // speed.
        //frontLeftDrive.setPower(maxSpeed * (frontLeftPower / maxPower));
        //frontRightDrive.setPower(maxSpeed * (frontRightPower / maxPower));
       // backLeftDrive.setPower(maxSpeed * (backLeftPower / maxPower));
        //backRightDrive.setPower(maxSpeed * (backRightPower / maxPower));


        localizer.update();

        TurretConstants.robotPos =
                new Translation2d(
                        localizer.state().pose().x(),
                        localizer.state().pose().y()
                );
        TurretConstants.robotRotation = new Rotation2d(localizer.state().pose().heading());

        telemetry.addData("robot position", TurretConstants.robotPos);
        telemetry.addData("robot position", TurretConstants.robotRotation);

    }
}
