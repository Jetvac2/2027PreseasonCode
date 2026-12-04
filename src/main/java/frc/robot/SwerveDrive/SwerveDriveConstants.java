package frc.robot.SwerveDrive;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.util.Units;
import frc.robot.RobotModeConstants;

public final class SwerveDriveConstants {
        // Driver Interaction constants
        public static final double kMaxSpeedMetersPerSecond = 4.3;
        public static final double kMaxRotationAnglePerSecond = 11.4;

        // Name of the CAN Bus the Swerve Drive is on.
        public static final String kCANLoopName = "rio";

        // Swerve Module Configuration Constants
        public static final String kFrontLeftModuleName = "FrontLeftModule";
        public static final String kFrontRightModuleName = "FrontRightModule";
        public static final String kBackLeftModuleName = "BackLeftModule";
        public static final String kBackRightModuleName = "BackRightModule";

        // Drive Motor CANIDs
        public static final int kFrontLeftDriveMotorCANID = 5;
        public static final int kFrontRightDriveMotorCANID = 6;
        public static final int kBackLeftDriveMotorCANID = 7;
        public static final int kBackRightDriveMotorCANID = 8;
        public static final boolean kFrontLeftDriveMotorInverted = RobotModeConstants.kIsNotSim ? false : false;
        public static final boolean kFrontRightDriveMotorInverted = RobotModeConstants.kIsNotSim ? false : false;
        public static final boolean kBackLeftDriveMotorInverted = RobotModeConstants.kIsNotSim ? false : false;
        public static final boolean kBackRightDriveMotorInverted = RobotModeConstants.kIsNotSim ? false : false;

        // Turn Motor CANIDs
        public static final int kFrontLeftTurnMotorCANID = 9;
        public static final int kFrontRightTurnMotorCANID = 10;
        public static final int kBackLeftTurnMotorCANID = 11;
        public static final int kBackRightTurnMotorCANID = 12;

        public static final boolean kFrontLeftTurnMotorInverted = RobotModeConstants.kIsNotSim ? false : true;
        public static final boolean kFrontRightTurnMotorInverted = RobotModeConstants.kIsNotSim ? false : true;
        public static final boolean kBackLeftTurnMotorInverted = RobotModeConstants.kIsNotSim ? false : true;
        public static final boolean kBackRightTurnMotorInverted = RobotModeConstants.kIsNotSim ? false : true;

        // Turning Absolute Encoder CANIDs
        public static final int kFrontLeftTurningAbsoluteEncoderCANID = 13;
        public static final int kFrontRightTurningAbsoluteEncoderCANID = 14;
        public static final int kBackLeftTurningAbsoluteEncoderCANID = 15;
        public static final int kBackRightTurningAbsoluteEncoderCANID = 16;

        // Turning Absolute Encoder Offsets in rotations
        public static final double kFrontLeftTurningAbsoluteEncoderOffsetRotations = 0.457275; //Done
        public static final double kFrontRightTurningAbsoluteEncoderOffsetRotations= 0.964600; //
        public static final double kBackLeftTurningAbsoluteEncoderOffsetRotations = 0.925049;
        public static final double kBackRightTurningAbsoluteEncoderOffsetRotations = 0.749756;
    
        public static final int kGyroCANID = 17; 

        // Kinematic Configuration

        public static final double kDistanceBetweenCentersOfRightAndLeftWheels = Units.inchesToMeters(23.75);
        public static final double kDistanceBetweenCentersOfFrontAndBackWheels = Units.inchesToMeters(23.75);
        public static final double kRadiusFromCenterToFarthestSwerveModule = Math
        .sqrt(((kDistanceBetweenCentersOfRightAndLeftWheels * kDistanceBetweenCentersOfRightAndLeftWheels)
            + (kDistanceBetweenCentersOfFrontAndBackWheels * kDistanceBetweenCentersOfFrontAndBackWheels)));

        public static final SwerveDriveKinematics kDriveKinematics = new SwerveDriveKinematics(
        new Translation2d(kDistanceBetweenCentersOfFrontAndBackWheels / 2,
            kDistanceBetweenCentersOfRightAndLeftWheels / 2),
        new Translation2d(kDistanceBetweenCentersOfFrontAndBackWheels / 2,
            -kDistanceBetweenCentersOfRightAndLeftWheels / 2),
        new Translation2d(-kDistanceBetweenCentersOfFrontAndBackWheels / 2,
            kDistanceBetweenCentersOfRightAndLeftWheels / 2),
        new Translation2d(-kDistanceBetweenCentersOfFrontAndBackWheels / 2,
            -kDistanceBetweenCentersOfRightAndLeftWheels / 2));
        
        public static final String kSwerveDriveModuleStatesLoggerBase = "SwerveDrive/ModuleStates/";
        public static final String kSwerveDriveChassisSpeedLoggerBase = "SwerveDrive/ChassisSpeeds/";
        public static final String kSwerveDriveDesiredChassisSpeedLoggerBase = "SwerveDrive/DesiredChassisSpeeds/";
        public static final double kVoltageForMaxSpeed = 12;
        public static final double kVoltageFeedforward = 0.1;
    }
