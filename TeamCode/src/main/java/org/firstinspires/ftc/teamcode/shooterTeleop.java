package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.CommandScheduler;
import com.arcrobotics.ftclib.command.button.Button;
import com.arcrobotics.ftclib.command.button.GamepadButton;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.arcrobotics.ftclib.geometry.Translation2d;
import com.arcrobotics.ftclib.kinematics.Odometry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;





@TeleOp
public class shooterTeleop extends OpMode {


    double velocityI;
    double velocityP;

    double odometryP = 3;
    double odometryI = 0.5;

    GamepadEx driveOp;
    Button dpadUp;
    Button dpadDown;
    shooterSubsystem shooter;

    Odometry odometry;


    public void init() {



        driveOp = new GamepadEx(gamepad1);
        dpadUp = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_UP);
        dpadDown  = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_DOWN);

        Button dpadLeft = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_LEFT);
        Button dpadRight  = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_RIGHT);



        shooter = new shooterSubsystem(hardwareMap, telemetry);
        shooterCommand shootCommand = new shooterCommand(shooter, telemetry);
        shooter.setDefaultCommand(shootCommand);

        Button A = new GamepadButton(driveOp, GamepadKeys.Button.A);
        Button B = new GamepadButton(driveOp, GamepadKeys.Button.B);
        Button rT = new GamepadButton(driveOp, GamepadKeys.Button.LEFT_BUMPER);
        Button lT = new GamepadButton(driveOp, GamepadKeys.Button.RIGHT_BUMPER);


        Button X = new GamepadButton(driveOp, GamepadKeys.Button.X);
        Button Y = new GamepadButton(driveOp, GamepadKeys.Button.Y);

        lT.whenPressed(() ->
        {
            velocityI += 0.1;
            shooter.setVelocityI(velocityI);
        });

        rT.whenPressed(() ->
        {
            velocityP += 0.1;
            shooter.setVelocityP(velocityP);
        });

        dpadLeft.whenPressed(() ->
        {
            odometryP += 0.01;
            shooter.setOdometryP(odometryP);
        });

        dpadRight.whenPressed(() ->
        {
            odometryI += 0.01;
            shooter.setOdometryI(odometryI);
        });

        dpadUp.whileHeld( () -> {
                        shooter.turnHood(1);
                }
        );
        dpadDown.whileHeld( () -> {
                    shooter.turnHood(-1);
                }
        );

        X.whenPressed(() ->
        {
            Constants.robotPos = Constants.robotPos.plus(new Translation2d(-1, 0));
        });
        B.whenPressed(() ->
        {
            Constants.robotPos = Constants.robotPos.plus(new Translation2d(1, 0));
        });
        Y.whenPressed(() ->
        {
            Constants.robotPos = Constants.robotPos.plus(new Translation2d(0, 1));
        });
        A.whenPressed(() ->
        {
            Constants.robotPos = Constants.robotPos.plus(new Translation2d(0, -1));
        });
    }

    @Override
    public void loop() {
        driveOp.readButtons();
        CommandScheduler.getInstance().run();

    }
}
