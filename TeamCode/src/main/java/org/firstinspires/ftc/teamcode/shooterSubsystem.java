package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.controller.PIDController;
import com.arcrobotics.ftclib.drivebase.MecanumDrive;
import com.arcrobotics.ftclib.geometry.Rotation2d;
import com.arcrobotics.ftclib.geometry.Translation2d;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.opencv.video.KalmanFilter;

import java.util.List;

public class shooterSubsystem extends SubsystemBase {
    public static int[] cellIDs_1 = TurretConstants.cellIDs_R1;
    public static int[] cellIDs_2 = TurretConstants.cellIDs_R2;
    public static Translation2d cellPosition_1 = TurretConstants.R1_up;
    public static Translation2d cellPosition_2 = TurretConstants.R2_up;
    public int validIDCount_1;
    public int validIDCount_2;
    public double cellDistance;

    public Telemetry telemetry;

    KalmanFilter kalman;
    public double velocityP;
    public double velocityI;
    public double servoPos;

    public Translation2d cellToRobot;
    public double encoderP = 3;
    public double encoderI = 0.5;

    PIDController velocityPID = new PIDController(0.1, 0, 0.1);
    PIDController encoderPID = new PIDController(1.25, 0, 0.1);
    // Tries to turn the turret towards the bucket using the angle of the
    // motor amd the position of the robot
    PIDController cameraPID = new PIDController(-0.05, 0, 0);
    public Servo servoLeft;
    public Servo servoRight;
    public DcMotorEx flywheelMotor;

    public DcMotor turretMotor;

    public Limelight3A limelight;

    public TurretConstants.TurretRunMode runMode = TurretConstants.TurretRunMode.LIMELIGHT_MODE;

    public shooterSubsystem(HardwareMap hardwareMap, Telemetry telemetry)
    {
        this.telemetry = telemetry;
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        limelight.pipelineSwitch(0);
        servoLeft = hardwareMap.get(Servo.class, "servoLeft");
        servoRight = hardwareMap.get(Servo.class, "servoRight");
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "flywheelMotor");
        turretMotor = hardwareMap.get(DcMotor.class, "turretMotor");
        cameraPID.setSetPoint(0);
        TurretConstants.servoOffset = servoLeft.getPosition();
        //setVelocity(4400 * 60 * 7);
        setHood(0.25);
    }

    public void activateLimelight()
    {
        limelight.setPollRateHz(100); // This sets how often we ask Limelight for data (100 times per second)
        limelight.start();
    }

    public LLResult getLatestResult()
    {
        return limelight.getLatestResult();
    }

    public double findDistance(LLResultTypes.FiducialResult fiducial)// returns in feet
    {
        double tagAngle = fiducial.getTargetYDegrees() + TurretConstants.limelightAngle;
        double tan = Math.tan(Math.toRadians(tagAngle));
        // tan = cellHeight / adjacent
        // tan * adjacent = cellHeight
        // adjacent = cellHeight / tan
        return TurretConstants.cellHeight / tan;

    }
    public TurretConstants.TurretRunMode runLimelightPID()
    {
        if (getTurretPosition().getRadians() > TurretConstants.turretLimit)
        {
            //runMode = TurretConstants.TurretRunMode.RESET_MODE;
        }
        LLResult result = getLatestResult();
        List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();

        double averageDistance_1 = 0;
        double averageDistance_2 = 0;

        double averageAngle_1 = 0;
        double averageAngle_2 = 0;
        double averageAngle = 0;
        double avg_yAngle_1 = -45984458;
        double avg_yAngle_2 = -45984458;

        validIDCount_1 = 0;
        validIDCount_2 = 0;
        telemetry.addData("ids", fiducials.toArray().length);
        for (LLResultTypes.FiducialResult fiducial: fiducials)
        {
            int id = fiducial.getFiducialId(); // The ID number of the fiducial
            for (int cellID: cellIDs_1)
            {
                if (id == cellID)
                {
                    double angle = fiducial.getTargetXDegrees();
                    double tag_yAngle = fiducial.getTargetYDegrees();
                    double distance = findDistance(fiducial);

                    telemetry.addData("angle", angle);
                    validIDCount_1 += 1;
                    averageAngle_1 = (averageAngle_1 * validIDCount_1 + angle) / (validIDCount_1  + 1);
                    avg_yAngle_1 = (avg_yAngle_1 * validIDCount_1 + tag_yAngle) / (validIDCount_1  + 1);
                    averageDistance_1 = (averageDistance_1 * validIDCount_1 + distance) / (validIDCount_1  + 1);
                }
            }
            for (int cellID: cellIDs_2)
            {
                if (id == cellID)
                {
                    double angle = fiducial.getTargetXDegrees();
                    double tag_yAngle = fiducial.getTargetYDegrees();
                    double distance = findDistance(fiducial);

                    telemetry.addData("angle", angle);

                    validIDCount_2 += 1;

                    averageAngle_2 = (averageAngle_2 * validIDCount_2 + angle) / (validIDCount_2  + 1);
                    avg_yAngle_2 = (avg_yAngle_2 * validIDCount_2 + tag_yAngle) / (validIDCount_2  + 1);
                    averageDistance_2 = (averageDistance_2 * validIDCount_2 + distance) / (validIDCount_2  + 1);
                }
            }

            if (avg_yAngle_2 > avg_yAngle_1)
            {
                averageAngle = averageAngle_2;
                cellDistance = averageDistance_2;
                TurretConstants.cellPos = cellPosition_2;
            }
            else
            {
                averageAngle = averageAngle_1;
                cellDistance = averageDistance_1;
                TurretConstants.cellPos = cellPosition_1;
            }
            telemetry.addData("cellDistance", cellDistance);
            telemetry.addData("cellDistance_2", cellToRobot.getDistance(new Translation2d(0, 0)));


            telemetry.addData("averageAngle", averageAngle);
        }

        if (avg_yAngle_2 > avg_yAngle_1)
        {
            if (validIDCount_2 < 3)
            {
                runMode = TurretConstants.TurretRunMode.ODOMETRY_MODE;
                runEncoderPID();
                telemetry.addData("true run mode", "ODOMETRY_ PID");
                return null;
            }
            else
            {
                runMode = TurretConstants.TurretRunMode.LIMELIGHT_MODE;
                turretMotor.setPower(cameraPID.calculate(averageAngle));
                return null;
            }
        }
        else
        {
            if (validIDCount_1 < 3)
            {
                runMode = TurretConstants.TurretRunMode.ODOMETRY_MODE;
                runEncoderPID();
                telemetry.addData("true run mode", "ODOMETRY_ PID");
                return null;
            }
            else
            {
                runMode = TurretConstants.TurretRunMode.LIMELIGHT_MODE;
                turretMotor.setPower(cameraPID.calculate(averageAngle));
                return null;
            }
        }

    }

    public void runReset()
    {
        encoderPID.setSetPoint(0);
        double power = encoderPID.calculate(getTurretPosition().getRadians());
        turretMotor.setPower(power);
        if (encoderPID.getPositionError() < 0.05);
        {
            runMode = TurretConstants.TurretRunMode.LIMELIGHT_MODE;
        }
    }

    //200 becomes -160
    double desiredAngle;
    public void runEncoderPID()
    {
        double angle = Math.atan2(cellToRobot.getY(), cellToRobot.getX()) + TurretConstants.robotRotation.getRadians() - TurretConstants.turretOffset;
        //desiredAngle = Math.atan2(cellToRobot.getY(), cellToRobot.getX()) + TurretConstants.robotRotation.getRadians() - TurretConstants.turretOffset;

        double absAngle = Math.abs(angle);
        double remainder = absAngle % Math.PI;
        double sign = Math.signum(angle);
        if (absAngle > Math.PI)
        {
            angle = -sign * (Math.PI - remainder);
        }


        //angle = Math.min(TurretConstants.turretMax, Math.max(angle, TurretConstants.turretMin));
        telemetry.addData("angle", angle);

        encoderPID.setSetPoint(angle);

        double power = encoderPID.calculate(
                getTurretPosition().getRadians()
        );
        turretMotor.setPower(power);

        telemetry.addData("distanceFromCell", cellToRobot);
        telemetry.addData("power", power);
        telemetry.addData("desiredRotation", encoderPID.getSetPoint());
        telemetry.addData("rotation", getTurretPosition());
        telemetry.addData("oP", encoderPID.getP());
        telemetry.addData("current velocity", getVelocity());
    }

    public Rotation2d getTurretPosition()
    {

        //496.435406345 ticks = 180 degrees = pi
        // 992.87081269 ticks = full rotation
        // try * 1.00718037757?
        return new Rotation2d(turretMotor.getCurrentPosition() / TurretConstants.turretCPR * 6.28 * 2.57);
    }


    public void runFlywheel() {
        flywheelMotor.setPower(1);
        telemetry.addData("current velocity", flywheelMotor.getVelocity() / 7);

        //telemetry.addData("vel PID", velocityPID.calculate(flywheelMotor.getVelocity()));

    }

    public void setVelocityI(double amount)
    {
        velocityI = amount;
        velocityPID.setP(velocityI);
    }

    public void setVelocityP(double amount)
    {
        velocityP = amount;
        velocityPID.setP(velocityP);
    }

    public void setEncoderP(double amount)
    {
        encoderP = amount;
        encoderPID.setP(encoderP);
    }
    public void setEncoderI(double amount)
    {
        encoderI = amount;
        encoderPID.setI(encoderI);
    }
    public void setVelocity(double amount)
    {
        velocityPID.setSetPoint(amount);
    }
    public double getVelocity()
    {
        return flywheelMotor.getVelocity();
    }
    public void calculateHood() // returns desired angle of servo
    {
        if (runMode == TurretConstants.TurretRunMode.ODOMETRY_MODE)
        {
            cellDistance = cellToRobot.getDistance(new Translation2d(0, 0));
        }
        double desiredShotAngle = Math.atan(TurretConstants.cellHeight / cellDistance) + TurretConstants.hoodAngleOffset;
        telemetry.addData("desiredShotAngle", desiredShotAngle);
        double desiredServoAngle = (Math.PI / 2 - desiredShotAngle) / 0.52; //scaled to actual range of hood, converted to rotations
        telemetry.addData("desiredServoAngle", desiredServoAngle);
        telemetry.addData("currentServoAngle", servoLeft.getPosition());


        setHood(Math.max(0, Math.min(192d/360d, desiredServoAngle)));
    }
    public void setHood(double output)
    {
        //output = output + TurretConstants.servoOffset;
        servoLeft.setPosition(output);
        servoRight.setPosition(-output);
    }

    public void turnHood(double output)
    {
        servoPos = servoLeft.getPosition();
        telemetry.addData("servo", servoPos);
        telemetry.addData("servo2", servoLeft.getPosition());
        if (Math.signum(output) == 1)
        {
            if (servoPos + 0.01 * output < 192/360)
            {
                servoPos += 0.01 * output;
            }
        }
        else
        {
            servoPos += 0.01 * output;
        }

        setHood(servoPos);
    }

    @Override
    public void periodic()
    {
        cellToRobot = new Translation2d(
                TurretConstants.cellPos.getX() - TurretConstants.robotPos.getX(),
                TurretConstants.cellPos.getY() - TurretConstants.robotPos.getY());

    }
}
