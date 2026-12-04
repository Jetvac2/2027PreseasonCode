package frc.robot.SwerveDrive;

import java.util.function.DoubleSupplier;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.SwerveDrive.DriveSubsystem.DriveSubsystem;

public class FieldOrientedDriveCommand extends Command {
    private final DriveSubsystem driveSubsystem;
    private final DoubleSupplier directionXSupplier;
    private final DoubleSupplier directionYSupplier;
    private final DoubleSupplier rotationSupplier;
    private final DoubleSupplier throttleSupplier;

    public FieldOrientedDriveCommand(
        DriveSubsystem driveSubsystem,
        DoubleSupplier directionXSupplier,
        DoubleSupplier directionYSupplier,
        DoubleSupplier rotationSupplier,
        DoubleSupplier throttleSupplier) {
        this.driveSubsystem = driveSubsystem;
        this.directionXSupplier = directionXSupplier;
        this.directionYSupplier = directionYSupplier;
        this.rotationSupplier = rotationSupplier;
        this.throttleSupplier = throttleSupplier;

        addRequirements(driveSubsystem);
    }

    @Override
    public void execute() {
        double rawDirectionX = directionXSupplier.getAsDouble();
        double rawDirectionY = directionYSupplier.getAsDouble();
        double stickLength = Math.hypot(rawDirectionX, rawDirectionY);
        double stickMagnitude = MathUtil.clamp(stickLength, 0.0, 1.0);
        double directionX = stickMagnitude > 1e-6 ? rawDirectionX / stickLength : 0.0;
        double directionY = stickMagnitude > 1e-6 ? rawDirectionY / stickLength : 0.0;

        double throttle = MathUtil.clamp(throttleSupplier.getAsDouble(), 0.0, 1.0);
        double speedMetersPerSecond = stickMagnitude * throttle * SwerveDriveConstants.kMaxSpeedMetersPerSecond;

        double velocityX = directionX * speedMetersPerSecond;
        double velocityY = directionY * speedMetersPerSecond;
        double rotationInput = MathUtil.clamp(rotationSupplier.getAsDouble(), -1.0, 1.0);
        double rotationSpeed = rotationInput * SwerveDriveConstants.kMaxRotationAnglePerSecond;

        driveSubsystem.drive(velocityX, velocityY, rotationSpeed, true);
    }

    @Override
    public void end(boolean interrupted) {
        driveSubsystem.stop();
    }
}