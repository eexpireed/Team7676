package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.robotcore.external.Telemetry;

import java.util.List;


public class shooterCommand extends CommandBase {

    private shooterSubsystem shooter;

    private Telemetry telemetry;

    private Gamepad gamepad;

    private Gamepad gamepad2;

    private boolean flywheelOn = false;


    public shooterCommand(shooterSubsystem shooter, Telemetry telemetry, Gamepad gamepad, Gamepad gamepad2) {
        this.shooter = shooter;
        addRequirements(shooter);
        this.telemetry = telemetry;
        this.gamepad = gamepad;
        this.gamepad2 = gamepad2;
    }

    public void initialize()
    {
        shooter.activateLimelight();
    }


    public void execute()
    {
        telemetry.addData("runMode", shooter.runMode);
        telemetry.addData("turret Pos", shooter.getTurretPosition());
        switch (shooter.runMode)
        {
            case RESET_MODE:
                shooter.runReset();
                break;
            case LIMELIGHT_MODE:
                shooter.runLimelightPID();
                break;
            case ODOMETRY_MODE:
                shooter.runLimelightPID();
                break;
            default:
                shooter.runLimelightPID();
                break;
        }

        shooter.runFlywheel();
        if (Math.abs(gamepad2.right_stick_y) > 0.1)
        {
            telemetry.addData("rotating", 0);
            shooter.turnHood(gamepad2.right_stick_y * 0.05);
        }
        if (gamepad.dpad_up)
        {
            shooter.turnHood(0.1);
        }
        if (gamepad.dpad_down)
        {
            shooter.turnHood(-0.1);
        }



    }






}
