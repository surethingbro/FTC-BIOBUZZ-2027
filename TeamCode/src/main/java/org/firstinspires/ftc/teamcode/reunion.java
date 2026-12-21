package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp
public class reunion extends OpMode{

    DcMotorEx left;
    DcMotorEx right;
    DcMotorEx backLeft;
    DcMotorEx backRight;
    DcMotorEx intake;

    public void init(){
        left = hardwareMap.get(DcMotorEx.class, "1");
        right = hardwareMap.get(DcMotorEx.class, "2");
        backRight = hardwareMap.get(DcMotorEx.class, "3");

        backLeft = hardwareMap.get(DcMotorEx.class, "4");
        intake = hardwareMap.get(DcMotorEx.class, "int");

        right.setDirection(DcMotorSimple.Direction.REVERSE);
        backRight.setDirection(DcMotorSimple.Direction.REVERSE);

        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        left.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        right.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

    }

    public void loop() {

        double forwardPower = -gamepad1.left_stick_y;
        double lateralPower = gamepad1.left_stick_x;
        double turnPower = -gamepad1.right_stick_x;

        double denominator = Math.max(Math.abs(forwardPower) + Math.abs(lateralPower) + Math.abs(turnPower), 1);
        double frontLeftPower = (forwardPower + turnPower + lateralPower) / denominator;
        double frontRightPower = (forwardPower  - turnPower - lateralPower) / denominator;
        double backLeftPower = (forwardPower + turnPower - lateralPower) / denominator;
        double backRightPower = (forwardPower - turnPower + lateralPower) / denominator;

        left.setPower(frontLeftPower);
        backLeft.setPower(backLeftPower);
        right.setPower(frontRightPower);
        backRight.setPower(backRightPower);

        if (gamepad1.a) {
            intake.setPower(1);
        } else if (gamepad1.b) {
            intake.setPower(-1);
        } else if (gamepad1.x) {
            intake.setPower(0);
        }
    }
}