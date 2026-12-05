package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class morgan_morgag {
    private DcMotor morgans_motor;
    private Servo elis_servo;

    public void init(HardwareMap hMap) {
       morgans_motor = hMap.get(DcMotor.class,"morgans_motor");
       elis_servo = hMap.get(Servo.class, "elis_servo");
    }

    public void morgan_motor(double power) {
        morgans_motor.setPower(power);
    }
    public void eli_servo(double hi) {
        elis_servo.setPosition(hi);
    }

}
