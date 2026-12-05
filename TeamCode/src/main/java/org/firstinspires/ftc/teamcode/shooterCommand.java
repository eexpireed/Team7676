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

    private boolean flywheelOn = false;


    public shooterCommand(shooterSubsystem shooter, Telemetry telemetry, Gamepad gamepad) {
        this.shooter = shooter;
        addRequirements(shooter);
        this.telemetry = telemetry;
        this.gamepad = gamepad;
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
        if (gamepad.aWasPressed())
        {
            flywheelOn = !flywheelOn;
        }
        if (flywheelOn)
        {
            shooter.runFlywheel();
        }
        else
        {
            shooter.flywheelMotor.setPower(0);
        }
        shooter.calculateHood();
    }






}
