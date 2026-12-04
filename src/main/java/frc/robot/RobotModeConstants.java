package frc.robot;

import edu.wpi.first.wpilibj.RobotBase;

public class RobotModeConstants {
    public static final boolean isInSimulation = RobotBase.isSimulation();
    public static final Mode currentMode = isInSimulation ? Mode.SIM : Mode.REAL;
    public static final boolean kIsNotSim = currentMode != Mode.SIM;
    public static final double kLoopPeriod = .02; 

    public static enum Mode {
        /** Running on a real robot. */
        REAL,
        /** Running a physics simulator. */
        SIM
    }
}