package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;

import org.firstinspires.ftc.robotcore.external.Telemetry;

import java.util.List;


public class shooterCommand extends CommandBase {

    private shooterSubsystem shooter;

    private Telemetry telemetry;


    public shooterCommand(shooterSubsystem shooter, Telemetry telemetry) {
        this.shooter = shooter;
        addRequirements(shooter);
        this.telemetry = telemetry;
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
        //shooter.runFlywheel();
        shooter.calculateHood();
    }






}
