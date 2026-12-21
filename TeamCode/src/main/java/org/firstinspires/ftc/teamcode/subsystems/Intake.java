/*package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.util.RobotConfig;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.units.measuretypes.AngularVelocity;

public class Intake implements Mechanism {
    NextMotor intake = new NextMotor(RobotController.expansionHub(), RobotConfig.intake);
    private State state;
    public enum State {
        FORWARD,
        REVERSE,
        OFF
    }

    private double power;
    private final double forward = 1.0;
    private final double reverse = -1.0;
    private final double off = 0;

    private AngularVelocity velocity;

    public Intake() {
        intake.setDirection(NextMotor.Direction.FORWARD); //i got no idea gotta check ts lolol
        state = State.OFF;
        power = off;
    }

    public void setState(State state) {
        this.state = state;
    }

    public Command setSpeed(State state) {
        return instant(() -> this.setState(state));
    }

    public double getSpeed() {
        return intake.getThrottle();
    }

    public void cycle() {
        if (state == State.FORWARD) state = State.REVERSE;
        else if (state == State.REVERSE) state = State.OFF;
        else state = State.FORWARD;
    }

    @Override
    public void periodic() {
        switch (state) {
            case FORWARD:
                intake.setThrottle(forward);
                break;
            case REVERSE:
                intake.setThrottle(reverse);
                break;
            case OFF:
                intake.setThrottle(off);
                break;
        }
    }
}
 */
