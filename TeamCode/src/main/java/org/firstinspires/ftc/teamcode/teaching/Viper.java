package org.firstinspires.ftc.teamcode.teaching;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

@Disabled
public class Viper extends OpMode {

    public DcMotorEx viperMotor;

    public final double GEAR_RATIO = 250047.0 / 4913.0; //This is the exact gear ratio of the 50.9:1 Yellow Jacket gearbox
    public final double TICKS_PER_CM = 28 * GEAR_RATIO / (3.82 * Math.PI);

    final double viper_extended = -5860; //Reported ticks after fully extending the viper
    final double viper_retracted = 0;
    double viperPosition = (int) viper_retracted;

    @Override
    public void init() {

        viperMotor = hardwareMap.get(DcMotorEx.class, "viper");
        viperMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        viperMotor.setCurrentAlert(5, CurrentUnit.AMPS);
        viperMotor.setTargetPosition(0);
        viperMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        viperMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);


        telemetry.addLine("Robot Ready.");
        telemetry.update();
    }

    @Override
    public void loop() {

        if (gamepad1.a) {
            viperPosition = viper_extended;
        }
        else if (gamepad1.x) {
            viperPosition = viper_retracted;
        }

        viperMotor.setTargetPosition((int) viperPosition);
        viperMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        viperMotor.setVelocity(1500);

        if (viperMotor.isOverCurrent()) {
            telemetry.addLine("EXCEEDED CURRENT");
        }

        telemetry.addData("Ticks:", viperMotor.getCurrentPosition());
        telemetry.addData("CM fully extended", (-5810 / TICKS_PER_CM) * -1 );
        telemetry.update();

    }
}