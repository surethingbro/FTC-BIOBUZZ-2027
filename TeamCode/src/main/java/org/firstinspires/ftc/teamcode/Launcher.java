package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp
public class Launcher extends OpMode {

    DcMotorEx rightLauncher;
    DcMotorEx leftLauncher;

    double p = 0;

    @Override
    public void init() {
        leftLauncher = hardwareMap.get(DcMotorEx.class, "l");
        rightLauncher = hardwareMap.get(DcMotorEx.class, "r");

    }

    @Override
    public void loop() {

        double stick = -gamepad1.left_stick_y;

        if (Math.abs(stick) > 0.05) { p += 0.001; }

        p = (p > 1) ? 1 : p;

        if (gamepad1.b) { p = 0; }

        telemetry.addData("p", p);
        telemetry.update();

        leftLauncher.setPower(p);
        rightLauncher.setPower(-p);

    }
}