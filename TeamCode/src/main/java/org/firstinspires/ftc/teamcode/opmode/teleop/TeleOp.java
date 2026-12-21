/*package org.firstinspires.ftc.teamcode.opmode.teleop;

import com.pedropathing.ivy.Scheduler;

import org.firstinspires.ftc.teamcode.bobot.Bobot;
import static com.pedropathing.ivy.commands.Commands.instant;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;
import dev.nextftc.robot.triggers.Trigger;

@NextTeleop(name = "test")
public class TeleOp extends NextOpMode {
    private final Bobot bobot;

    public TeleOp(Bobot bobot) {
        super(bobot);
        this.bobot = bobot;

        Scheduler.reset();
    }

    @Override
    public void start() {
        Trigger.Companion.getDefaultEventLoop().clear();

        CommandGamepad g1 = new CommandGamepad(gamepad1);
        CommandGamepad g2 = new CommandGamepad(gamepad2);

        g1.leftBumper().onTrue(instant(() ->bobot.getIntake().cycle()));
        bobot.startDrive(gamepad1);

    }

    @Override
    public void periodic() {
        telemetry.addData("Intake Speed", bobot.getIntake().getSpeed());
        telemetry.update();
    }

    @Override
    public void end() {}
}


 */