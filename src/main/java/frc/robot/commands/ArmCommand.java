package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import frc.robot.States.ArmStates;
import frc.robot.subsystems.ArmSubsystem;

public class ArmCommand extends Command {

    private final ArmSubsystem s_arm;
    private ArmStates state;

    public ArmCommand(ArmSubsystem s_arm) {
        this.s_arm = s_arm;
        addRequirements(s_arm);
    }

    public InstantCommand setArmState(ArmStates state) {
        this.state = state;
        return new InstantCommand(() -> s_arm.setArmState(state));
    }
}
