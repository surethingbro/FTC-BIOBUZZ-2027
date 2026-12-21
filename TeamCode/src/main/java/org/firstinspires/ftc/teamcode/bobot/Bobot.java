/*
package org.firstinspires.ftc.teamcode.bobot;


import com.qualcomm.robotcore.hardware.Gamepad;

import androidx.annotation.NonNull;

//import org.firstinspires.ftc.teamcode.subsystems.Chassis;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.util.Alliance;

import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;
import dev.nextftc.robot.drive.DriveCommands;

public class Bobot implements NextRobot {

    private Alliance alliance;

    private final Chassis chassis = new Chassis();
    private final Intake intake = new Intake();

    public Bobot() {}

    public Chassis getChassis() {
        return chassis;
    }

    public Intake getIntake() {
        return intake;
    }

    public void setAlliance(Alliance alliance) {
        this.alliance = alliance;
    }

    public Alliance getAlliance() {
        return alliance;
    }

    public void startDrive(Gamepad gamepad1) {
        DriveCommands.mecanumDrive(
                chassis.left,
                chassis.right,
                chassis.backLeft,
                chassis.backRight,
                gamepad1
        ).schedule();
    }

    //add init and launch


    @NonNull
    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(intake, chassis);
    }
}
*/