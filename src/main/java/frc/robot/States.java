package frc.robot;
public class States {

    public static enum ArmStates {
        UP(180),
        Down(-50),
        STOP(0);

        public final double degrees;

        ArmStates(double degrees) {
            this.degrees = degrees;
        }
    }

}
