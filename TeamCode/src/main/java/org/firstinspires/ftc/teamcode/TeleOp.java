package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp (name="TeleOp")
public class TeleOp extends OpMode {

    private Intake intake;
    private Pushback pushback;
    private Transfer transfer;

    @Override
    public void init() {
        intake = new Intake();
        pushback = new Pushback();
        transfer = new Transfer();

        intake.init(hardwareMap);
        pushback.init(hardwareMap);
        transfer.init(hardwareMap);
    }

    @Override
    public void loop() {
        if (gamepad1.left_trigger_pressed) {
            intake.rotate(1);
        } else if (gamepad1.left_bumper) {
            intake.rotate(-1);
        } else {
            intake.rotate(1);
        }

        if (gamepad1.left_bumper) {
            pushback.rotate(1);
        } else {
            pushback.rotate(0);
        }
    }
}

