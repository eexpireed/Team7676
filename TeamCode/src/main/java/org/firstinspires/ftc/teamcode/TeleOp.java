package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandScheduler;
import com.arcrobotics.ftclib.command.button.Button;
import com.arcrobotics.ftclib.command.button.GamepadButton;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.arcrobotics.ftclib.kinematics.HolonomicOdometry;
import com.arcrobotics.ftclib.kinematics.Odometry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp (name="TeleOp Blue")
public class TeleOp extends OpMode {

    private Intake intake;
    private Transfer transfer;
    private Drive drive;

    GamepadEx driveOp;
    Button dpadUp;
    Button dpadDown;
    shooterSubsystem shooter;

    public double bugs = Math.sqrt(-1);

    @Override
    public void init() {

        driveOp = new GamepadEx(gamepad1);
        dpadUp = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_UP);
        dpadDown  = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_DOWN);

        Button dpadLeft = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_LEFT);
        Button dpadRight  = new GamepadButton(driveOp, GamepadKeys.Button.DPAD_RIGHT);



        drive = new Drive();
        intake = new Intake();
        transfer = new Transfer();
        transfer.init(hardwareMap, telemetry);

        drive.init(hardwareMap, telemetry);
        intake.init(hardwareMap);

        shooter = new shooterSubsystem(hardwareMap, telemetry);
        shooter.cellIDs_1 = TurretConstants.cellIDs_B1;
        shooter.cellIDs_2 = TurretConstants.cellIDs_B2;
        shooter.cellPosition_1 = TurretConstants.R1_up; //intentionally r1
        shooter.cellPosition_1 = TurretConstants.R2_up;




        shooterCommand shootCommand = new shooterCommand(shooter, telemetry, gamepad1, gamepad2);
        shooter.setDefaultCommand(shootCommand);
    }

    @Override
    public void loop() {
        telemetry.addData("transfer servo", transfer.transferServo.getPosition());
        driveOp.readButtons();
        CommandScheduler.getInstance().run();

        drive.move(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);


        if (gamepad1.left_trigger_pressed) {
            intake.rotate(.8);
        } else if (gamepad1.left_bumper) {
            intake.rotate(-.8);
        } else {
            intake.rotate(0);
        }

        if (gamepad1.right_trigger_pressed) {
            transfer.rotate(0);
        } else {
            transfer.rotate(1);
        }

    }
}

