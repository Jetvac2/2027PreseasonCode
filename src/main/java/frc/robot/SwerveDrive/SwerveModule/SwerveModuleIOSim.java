package frc.robot.SwerveDrive.SwerveModule;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.numbers.N1;
import edu.wpi.first.math.numbers.N2;
import edu.wpi.first.math.system.LinearSystem;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import frc.robot.SwerveDrive.SwerveModuleConstants;

public class SwerveModuleIOSim implements SwerveModuleIO {
    private static final double LOOP_PERIOD_SECS = 0.02;

    LinearSystem<N2, N1, N2> driveMotorLinearSystem = edu.wpi.first.math.system.plant.LinearSystemId.createDCMotorSystem(DCMotor.getKrakenX60(1), .025 / SwerveModuleConstants.kDriveGearRatio, 1);
    LinearSystem<N2, N1, N2> turnMotorLinearSystem = edu.wpi.first.math.system.plant.LinearSystemId.createDCMotorSystem(DCMotor.getKrakenX60(1), 0.004 / SwerveModuleConstants.kTurningGearRatio, 1);

    private DCMotorSim driveMotor = new DCMotorSim(driveMotorLinearSystem, DCMotor.getKrakenX60(1));
    private DCMotorSim turnMotor = new DCMotorSim(turnMotorLinearSystem, DCMotor.getKrakenX60(1));

    private double desiredMotorRotations = 0.0;
    private double driveVolts = 0.0;

    private String swerveModuleName;

    public SwerveModuleIOSim(String swerveModuleName) {
        this.swerveModuleName = swerveModuleName;
    }

    @Override
    public void updateInputs(SwerveModuleIOInputs inputs) {
        this.driveMotor.update(LOOP_PERIOD_SECS);
        this.turnMotor.setAngle(this.desiredMotorRotations * 2.0 * Math.PI);

        inputs.driveMotorRotations = this.driveMotor.getAngularPositionRotations();
        inputs.driveMotorRPM = this.driveMotor.getAngularVelocityRPM();
        inputs.driveMotorSpeedMetersPerSecond = inputs.driveMotorRPM * SwerveModuleConstants.kDriveConversionVelocityFactor;
        inputs.driveMotorDistanceMeters = (inputs.driveMotorRotations / SwerveModuleConstants.kDriveGearRatio) * SwerveModuleConstants.kWheelDistancePerRotation;
        inputs.driveMotorAppliedVolts = this.driveVolts;
        inputs.driveMotorCurrentAmps = new double[] {this.driveMotor.getCurrentDrawAmps()};

        inputs.turnMotorAbsolutePositionRotations = this.turnMotor.getAngularPositionRotations();
        inputs.turnMotorRelitivePositionRotations = this.turnMotor.getAngularPositionRotations();
        inputs.wheelAngleRelitivePositionRotations = inputs.turnMotorRelitivePositionRotations / SwerveModuleConstants.kTurningGearRatio;
        inputs.turnMotorRPM = 0.0;
        inputs.turnMotorAppliedVolts = 0.0;
        inputs.turnMotorCurrentAmps = new double[] {0.0};

        this.driveMotor.setInputVoltage(this.driveVolts);
    }

    @Override
    public void setDesiredModuleDriveVoltage(double desiredVoltage) {
        this.driveVolts = desiredVoltage;
    }

    public void setDesiredModuleAngle(Rotation2d desiredModuleAngle) {
        double desiredModuleRotations = desiredModuleAngle.getRotations();
        double desiredMotorRotation = desiredModuleRotations * SwerveModuleConstants.kTurningGearRatio;

        Logger.recordOutput(SwerveModuleConstants.kSwerveModuleOutputLoggerBase + swerveModuleName + "DesiredModuleRotations", desiredModuleRotations);
        Logger.recordOutput(SwerveModuleConstants.kSwerveModuleOutputLoggerBase + swerveModuleName + "DesiredMotorRotations", desiredMotorRotation);

        this.desiredMotorRotations = desiredMotorRotation;
    }
}