package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.Command;
import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class manualTurret extends CommandBase {

    public shooterSubsystem shooter;

    public Gamepad gamepad;
    public manualTurret(shooterSubsystem shooter, Gamepad gamepad)
    {
        this.shooter = shooter;
        this.gamepad = gamepad;
        addRequirements(shooter);
    }


    public void execute()
    {
        shooter.turretMotor.setPower(gamepad.left_stick_x);
        shooter.turnHood(gamepad.right_stick_y * 0.1);
    }
}
