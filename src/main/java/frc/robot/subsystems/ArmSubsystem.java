package frc.robot.subsystems;

import static edu.wpi.first.units.Units.Degrees;

import com.ctre.phoenix6.hardware.CANcoder;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.States;
import frc.robot.States.ArmStates;

public class ArmSubsystem extends SubsystemBase {

    private final SparkFlex m_arm;
    private final CANcoder encoder;
    private final PIDController pid;
    private ArmStates i_state;

    public ArmSubsystem() {
        m_arm = new SparkFlex(1, MotorType.kBrushless);
        encoder = new CANcoder(2);
        pid = new PIDController(Constants.ArmConstants.kP, Constants.ArmConstants.kP, Constants.ArmConstants.kP);
        i_state = ArmStates.STOP;

        pid.setSetpoint(i_state.degrees);
    }

    @Override
    public void periodic() {

        double degrees = getArmPos();
        double speed = pid.calculate(degrees);
        m_arm.set(speed);

        setSmartDashboard();
    }

    public ArmStates getState() {
        return i_state;
    }

    public boolean atSetPoint() {
        return pid.atSetpoint();
    }

    public double getArmPos() {
        return Units.rotationsToDegrees(encoder.getPosition().getValueAsDouble());
    }

    public void disableArm() {
        m_arm.disable();
    }

    public void setArmState(ArmStates state) {
        i_state = state;
        pid.setSetpoint(i_state.degrees);
    }

    public void setSmartDashboard() {
        SmartDashboard.putNumber("Arm degrees", getArmPos());
        SmartDashboard.putNumber("Arm States Degrees", i_state.degrees);
    }
}
