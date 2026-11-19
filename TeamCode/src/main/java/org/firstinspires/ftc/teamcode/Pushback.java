package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Pushback {

    private CRServo pushbackMotor;

    public void init(HardwareMap hMap) {
        pushbackMotor = hMap.get(CRServo.class,"pushback");
    }

    public void rotate(double power) {
        pushbackMotor.setPower(power);
    }
}
