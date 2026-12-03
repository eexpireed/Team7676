package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.controller.PIDController;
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

import java.util.List;

public class shooterSubsystem extends SubsystemBase {


    public int[] cellIDs_R1 =  {30, 31, 32, 33};
    public int[] cellIDs_R2 =  {34, 35, 36, 37};
    public int[] cellIDs_B1 =  {38, 39, 40, 41};
    public int[] cellIDs_B2 =  {42, 43, 44, 45};
    public int[] cellIDs_1 = cellIDs_R1;
    public int[] cellIDs_2 = cellIDs_R2;


    public int validIDCount_1;
    public int validIDCount_2;

    public double cellDistance;
    public Telemetry telemetry;

    //PIDController encoderPID = new PIDController(0.1, 0, 0.1);
    public double velocityP;
    public double velocityI;

    public double servoPos;

    public Translation2d cellAdjusted;

    public double encoderP = 3;
    public double encoderI = 0.5;

    PIDController velocityPID = new PIDController(0.1, 0, 0.1);

    PIDController encoderPID = new PIDController(2, 0, 0.1);
    PIDController cameraPID = new PIDController(-0.05, 0, 0);

    public Servo servoLeft;
    public Servo servoRight;
    public DcMotorEx flywheelMotor;

    public DcMotor turretMotor;

    public Limelight3A limelight;

    public Constants.TurretRunMode runMode = Constants.TurretRunMode.LIMELIGHT_MODE;

    public shooterSubsystem(HardwareMap hardwareMap, Telemetry telemetry)
    {
        this.telemetry = telemetry;
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        servoLeft = hardwareMap.get(Servo.class, "servoLeft");
        servoRight = hardwareMap.get(Servo.class, "servoRight");
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "flywheelMotor");
        turretMotor = hardwareMap.get(DcMotor.class, "turretMotor");
        cameraPID.setSetPoint(0);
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

    public double findDistance(LLResultTypes.FiducialResult fiducial)
    {
        double tagAngle = fiducial.getTargetYDegrees();
        double tan = Math.tan(tagAngle + Constants.limelightAngle);
        // tan = cellHeight / adjacent
        // tan * adjacent = cellHeight
        // adjacent = cellHeight / tan
        return Constants.cellHeight / tan;
    }
    public Constants.TurretRunMode runLimelightPID()
    {
        if (getTurretPosition().getRadians() > Constants.turretLimit)
        {
            runMode = Constants.TurretRunMode.RESET_MODE;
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
            }
            else
            {
                averageAngle = averageAngle_1;
                cellDistance = averageDistance_1;
            }

            telemetry.addData("averageAngle", averageAngle);
        }

        if (validIDCount_1 == 0 && validIDCount_2 == 0)
        {
            runEncoderPID();
            telemetry.addData("true run mode", "ODOMETRY_ PID");
            return null;
        }
        else
        {
            turretMotor.setPower(cameraPID.calculate(averageAngle));
            return null;
        }
    }

    public void runReset()
    {
        encoderPID.setSetPoint(0);
        double power = encoderPID.calculate(getTurretPosition().getRadians());
        turretMotor.setPower(power);
        if (encoderPID.getPositionError() < 0.05);
        {
            runMode = Constants.TurretRunMode.LIMELIGHT_MODE;
        }
    }
    public void runEncoderPID()
    {
        double angle = Math.atan(cellAdjusted.getY() / cellAdjusted.getX()) - Constants.robotRotation.getRadians();
        angle = angle % Constants.turretLimit;
        angle = Math.min(Constants.turretMax, Math.max(angle, Constants.turretMin));

        encoderPID.setSetPoint(angle);

        double power = encoderPID.calculate(getTurretPosition().getRadians());
        turretMotor.setPower(power);

        telemetry.addData("distanceFromCell", cellAdjusted);
        telemetry.addData("power", power);
        telemetry.addData("desiredRotation", encoderPID.getSetPoint());
        telemetry.addData("rotation", getTurretPosition());
        telemetry.addData("oP", encoderPID.getP());
        telemetry.addData("current velocity", getVelocity());
    }

    public Rotation2d getTurretPosition()
    {
        return new Rotation2d(turretMotor.getCurrentPosition() / Constants.turretCPR * 6.28);
    }


    public void runFlywheel() {
        flywheelMotor.setPower(velocityPID.calculate(flywheelMotor.getVelocity()) + Constants.ff);
        telemetry.addData("current velocity", flywheelMotor.getVelocity() / 7);

        telemetry.addData("vel PID", velocityPID.calculate(flywheelMotor.getVelocity()));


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

    public double calculateHood() // returns desired angle of servo
    {
        double desiredShotAngle = Math.atan(Constants.cellHeight / cellDistance);
        desiredShotAngle = (90 - desiredShotAngle) / (Math.PI / 4); //scaled to actual range of hood
        return Math.max(0, Math.min(1, desiredShotAngle)) * ((double) 192 /360); // constrains
    }
    public void setHood(double output)
    {

        servoLeft.setPosition(output);
        servoRight.setPosition(-output);
    }

    public void turnHood(double output)
    {
        telemetry.addData("servo", servoPos);
        telemetry.addData("servo2", servoLeft.getPosition());
        if (servoPos + 0.01 * output < 192/360)
        {
            servoPos += 0.01 * output;
        }
        setHood(servoPos);
    }

    @Override
    public void periodic()
    {
        cellAdjusted = new Translation2d(
                Constants.cellPos.getX() - Constants.robotPos.getX(),
                Constants.cellPos.getY() - Constants.robotPos.getY());
    }
}
