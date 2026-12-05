package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake{

    private DcMotor leftMotor;
    private DcMotor rightMotor;

    public void init(final HardwareMap hMap) {
       leftMotor = hMap.get(DcMotor.class,"leftMotor");
       rightMotor = hMap.get(DcMotor.class,"rightMotor");
    }

    public void rotate(double power) {
        leftMotor.setPower(power);
        rightMotor.setPower(-power);
    }


}
