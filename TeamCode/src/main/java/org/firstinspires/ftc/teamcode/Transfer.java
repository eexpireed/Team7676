package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Transfer {

    private Servo transferServo = null; //transfer is 5

    Telemetry telemetry;
    public void init(HardwareMap hMap, Telemetry telemetry) {
        this.telemetry = telemetry;
        transferServo = hMap.get(Servo.class,"transfer");
    }

    public void rotate(double angle) {
        if (transferServo != null)
        {
            transferServo.setPosition(angle);
        }
        else{
            telemetry.addData("FATAL ERROR: FRIED SERVO DETECTED AT PORT 5 - EXTREME HAZARD - DISABLE ROBOT IMMEDIATELY", true);
        }
    }
}
