package frc.robot.SwerveDrive;

import edu.wpi.first.math.util.Units;

public final class SwerveModuleConstants {
    // Motor Control Configuration Values
    public static final double kPModuleDrivePIDValue = 0.0001;
    public static final double kIModuleDrivePIDValue = 0.00000125;
    public static final double kDModuleDrivePIDValue = 0;
    public static final double kFFModuleDrivePIDValue = 0;
    public static final double kIZoneModuleDrivePIDValue = 0.0;

    public static final double kPModuleSIMDrivePIDValue = .1;
    public static final double kIModuleSIMDrivePIDValue = 2;
    public static final double kDModuleSIMDrivePIDValue = 0;

    public static final double kPModuleTurnPIDValue = .24472;
    public static final double kIModuleTurnPIDValue = 0;
    public static final double kDModuleTurnPIDValue = 0;
    public static final double kFFModuleTurnPIDValue = 0;
    public static final double kIZoneModuleTurnPIDValue = 0.5 / 360; 

    public static final double kPModuleSIMTurnPIDValue = 1.5;
    public static final double kIModuleSIMTurnPIDValue = 0;
    public static final double kDModuleSIMTurnPIDValue = 0;

    public static final int kDriveMotorMaxVoltageSparkMaxTalonFX = 13;

    public static final int kTurnMotorMaxVoltageSparkMaxTalonFX = 2; 

    public static final double kWheelDiameterMeters = Units.inchesToMeters(3.8338048662);//3.9547073083);//Units.inchesToMeters(3.86060506);//Units.inchesToMeters(3.733428923);// 3.83931974016;
    public static final double kDriveGearRatio = 7.125;
    public static final double kTurningGearRatio = 12.8/1;

    public static final double kWheelDistancePerRotation = kWheelDiameterMeters * Math.PI;
    public static final double kDriveConversionPositionFactor = kWheelDistancePerRotation / kDriveGearRatio;
    public static final double kDriveConversionVelocityFactor = kDriveConversionPositionFactor / 60.0; 
    public static final String kSwerveModuleOutputLoggerBase = "SwerveDrive/Modules/";
}

