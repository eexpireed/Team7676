package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class manualTurret extends SubsystemBase {
    public Servo servoLeft;
    public Servo servoRight;
    public DcMotorEx flywheelMotor;

    public DcMotor turretMotor;

    public GamepadEx gamepad2;

    public Telemetry telemetry;

    public manualTurret(HardwareMap hardwareMap, Telemetry telemetry, GamepadEx gamepad2)
    {
        this.telemetry = telemetry;
        this.gamepad2 = gamepad2;
        servoLeft = hardwareMap.get(Servo.class, "servoLeft");
        servoRight = hardwareMap.get(Servo.class, "servoRight");
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "flywheelMotor");
        turretMotor = hardwareMap.get(DcMotor.class, "turretMotor");
    }

    public void turnHood(double output)
    {

        double servoPos = servoLeft.getPosition();
        telemetry.addData("servo", servoPos);
        telemetry.addData("servo2", servoLeft.getPosition());
        if (servoPos + 0.01 * output < 192/360)
        {
            servoPos += 0.01 * output;
        }
        servoLeft.setPosition(servoPos);
        servoRight.setPosition(-output);
    }

    public void periodic()
    {
        turretMotor.setPower(gamepad2.getLeftX());
        turnHood(gamepad2.getLeftY() * 0.1);
    }
}
