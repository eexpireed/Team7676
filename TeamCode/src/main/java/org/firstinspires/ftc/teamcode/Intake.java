package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake{

    private DcMotor intakeMotor;

    public void init(final HardwareMap hMap) {
        intakeMotor = hMap.get(DcMotor.class,"intake");
    }

    public void rotate(double power) {
        intakeMotor.setPower(power);
    }
}
