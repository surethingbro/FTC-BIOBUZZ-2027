package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp
public class Prototype extends OpMode {

    DcMotorEx l;
    DcMotorEx r;
    DcMotorEx bl;
    DcMotorEx br;

    DcMotorEx s;
    DcMotorEx i;

    double p = 0;

    @Override
    public void init() {
        l = hardwareMap.get(DcMotorEx.class, "0");
        r = hardwareMap.get(DcMotorEx.class, "1");
        bl = hardwareMap.get(DcMotorEx.class, "2");
        br = hardwareMap.get(DcMotorEx.class, "3");


        s = hardwareMap.get(DcMotorEx.class, "00");
        i = hardwareMap.get(DcMotorEx.class, "01");

        r.setDirection(DcMotorSimple.Direction.REVERSE);
        br.setDirection(DcMotorSimple.Direction.REVERSE);

        l.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        r.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        br.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    @Override
    public void loop() {

        double  forwardPower = -gamepad1.left_stick_y;
        double lateralPower = gamepad1.left_stick_x;
        double turnPower = -gamepad1.right_stick_x;

        double denominator = Math.max(Math.abs(forwardPower) + Math.abs(lateralPower) + Math.abs(turnPower), 1);
        double frontLeftPower = (forwardPower + turnPower + lateralPower) / denominator;
        double frontRightPower = (forwardPower  - turnPower - lateralPower) / denominator;
        double backLeftPower = (forwardPower + turnPower - lateralPower) / denominator;
        double backRightPower = (forwardPower - turnPower + lateralPower) / denominator;

        l.setPower(frontLeftPower);
        bl.setPower(backLeftPower);
        r.setPower(frontRightPower);
        br.setPower(backRightPower);

        double extra = gamepad2.left_stick_y;

        if (Math.abs(extra) > 0.05) { p -= Math.signum(extra) * 0.001; }
        p = (p > 1) ? 1 : p;
        p = (p < -1) ? -1 : p;

        if (gamepad2.b) { p = 0; }
        s.setPower(-p);
        i.setPower(p);

        telemetry.addData("p", p);
        telemetry.update();
    }
}