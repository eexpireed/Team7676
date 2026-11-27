package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;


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
        }
        shooter.runFlywheel();
    }






}
