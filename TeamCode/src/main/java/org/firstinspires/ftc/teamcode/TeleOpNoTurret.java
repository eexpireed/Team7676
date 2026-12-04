package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.button.Button;
import com.arcrobotics.ftclib.command.button.GamepadButton;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp (name="TeleOpNoTurret")
public class TeleOpNoTurret extends OpMode {


    private Drive drive;
    GamepadEx driveOp;
    Button dpadUp;
    Button dpadDown;

    Transfer transfer;

    Intake intake;
    shooterSubsystem shooter;

    @Override
    public void init() {

        driveOp = new GamepadEx(gamepad1);
        dpadUp = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_UP);
        dpadDown  = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_DOWN);

        transfer = new Transfer();

        drive = new Drive();

        intake = new Intake();

        transfer.init(hardwareMap, telemetry);
        intake.init(hardwareMap);
        drive.init(hardwareMap, telemetry);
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

        if (gamepad1.right_trigger_pressed) {
            transfer.rotate(0.8);
        } else {
            transfer.rotate(0);
        }

    }
}

