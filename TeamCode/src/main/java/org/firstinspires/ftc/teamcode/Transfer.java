package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Transfer {

    private Servo transferMotor;

    public void init(HardwareMap hMap) {
        transferMotor = hMap.get(Servo.class,"transfer");
    }

    public void rotate(double angle) {
        transferMotor.setPosition(angle);
    }
}
