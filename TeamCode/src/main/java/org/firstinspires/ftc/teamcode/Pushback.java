package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Pushback {

    private CRServo pushbackServo;

    public void init(HardwareMap hMap) {
        pushbackServo = hMap.get(CRServo.class,"pushback");
    }

    public void rotate(double power) {
        pushbackServo.setPower(power);
    }
}
