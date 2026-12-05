package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp (name="TeleOp")
public class TeleOp extends OpMode {

    //private Intake intake;
    //private Pushback pushback;
    //private Transfer transfer;
    private Drive drive;
    private morgan_morgag eli_ele;

    @Override
    public void init() {
        drive = new Drive();
        eli_ele = new morgan_morgag();

        //intake = new Intake();
        //pushback = new Pushback();
        //transfer = new Transfer();

        drive.init(hardwareMap);
        eli_ele.init(hardwareMap);
        //intake.init(hardwareMap);
        //pushback.init(hardwareMap);
        //transfer.init(hardwareMap);
    }

    @Override
    public void loop() {
        drive.move(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);
        /*if (gamepad1.left_trigger_pressed) {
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
        }*/
    }
}

