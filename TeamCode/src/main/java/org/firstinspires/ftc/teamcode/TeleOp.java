package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.button.Button;
import com.arcrobotics.ftclib.command.button.GamepadButton;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.arcrobotics.ftclib.kinematics.HolonomicOdometry;
import com.arcrobotics.ftclib.kinematics.Odometry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp (name="TeleOp")
public class TeleOp extends OpMode {

    private Intake intake;
    private Pushback pushback;
    private Transfer transfer;
    private Drive drive;

    GamepadEx driveOp;
    Button dpadUp;
    Button dpadDown;
    shooterSubsystem shooter;

    @Override
    public void init() {

        driveOp = new GamepadEx(gamepad1);
        dpadUp = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_UP);
        dpadDown  = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_DOWN);

        Button dpadLeft = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_LEFT);
        Button dpadRight  = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_RIGHT);

        shooter = new shooterSubsystem(hardwareMap, telemetry);
        shooterCommand shootCommand = new shooterCommand(shooter, telemetry);
        shooter.setDefaultCommand(shootCommand);

        drive = new Drive();
        intake = new Intake();
        //pushback = new Pushback();
        //transfer = new Transfer();

        drive.init(hardwareMap);
        //intake.init(hardwareMap);
        //pushback.init(hardwareMap);
        //transfer.init(hardwareMap);
    }

    @Override
    public void loop() {
        drive.move(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);

        if (gamepad1.left_trigger_pressed) {
            intake.rotate(1);
        } else if (gamepad1.left_bumper) {
            intake.rotate(-1);
        } else {
            intake.rotate(0);
        }
        /*
        if (gamepad1.left_bumper) {
            pushback.rotate(1);
        } else {
            pushback.rotate(0);
        }*/
    }
}

