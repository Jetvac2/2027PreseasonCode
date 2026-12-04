package frc.robot;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.SwerveDrive.DriveSubsystem.DriveSubsystem;
import frc.robot.SwerveDrive.FieldOrientedDriveCommand;
import frc.robot.SwerveDrive.SwerveDriveConstants;
import frc.robot.SwerveDrive.Gyro.GyroIOPigeon2;
import frc.robot.SwerveDrive.Gyro.GyroIOSim;
import frc.robot.SwerveDrive.SwerveModule.SwerveModuleIOSim;
import frc.robot.SwerveDrive.SwerveModule.SwerveModuleIOTalonFX;

public class RobotContainer {
    private static final int driverControllerPort = 0;

    private final XboxController driverController = new XboxController(driverControllerPort);
    private DriveSubsystem driveSubsystem;

    public RobotContainer() {
        createSubsystems();

        FieldOrientedDriveCommand defaultDriveCommand = new FieldOrientedDriveCommand(
            this.driveSubsystem,
            () -> -driverController.getLeftY(),
            () -> -driverController.getLeftX(),
            () -> -driverController.getRightX(),
            () -> driverController.getLeftTriggerAxis()
        );

        this.driveSubsystem.setDefaultCommand(defaultDriveCommand);
        configureBindings();
    }

    private void configureBindings() {
    }

    public Command getAutonomousCommand() {
        return Commands.none();
    }

    private void createSubsystems() {
        switch (RobotModeConstants.currentMode) {
            case SIM:
                driveSubsystem = new DriveSubsystem(
                    new SwerveModuleIOSim(SwerveDriveConstants.kFrontLeftModuleName),
                    new SwerveModuleIOSim(SwerveDriveConstants.kFrontRightModuleName),
                    new SwerveModuleIOSim(SwerveDriveConstants.kBackLeftModuleName),
                    new SwerveModuleIOSim(SwerveDriveConstants.kBackRightModuleName),
                    new GyroIOSim()
                );
                break;
            case REAL:
                driveSubsystem = new DriveSubsystem(
                    new SwerveModuleIOTalonFX(SwerveDriveConstants.kFrontLeftModuleName),
                    new SwerveModuleIOTalonFX(SwerveDriveConstants.kFrontRightModuleName),
                    new SwerveModuleIOTalonFX(SwerveDriveConstants.kBackLeftModuleName),
                    new SwerveModuleIOTalonFX(SwerveDriveConstants.kBackRightModuleName),
                    new GyroIOPigeon2()
                );
                break;
            default:
                break;
        }
    }
}