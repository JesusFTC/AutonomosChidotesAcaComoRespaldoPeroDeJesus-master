package org.firstinspires.ftc.teamcode.ChasisPruebas;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.hardware.motors.Motor;

import org.firstinspires.ftc.teamcode.ConfigureIMU;

public class ChasisPruebasSubsystem extends SubsystemBase {
    private final Motor fl_motor;
    private final Motor fr_motor;
    private final Motor bl_motor;
    private final Motor br_motor;
    private ConfigureIMU heading;
    private PIDController pidRotation;
    private GamepadEx gamepadEx;
    // ---------------------------------------


    public ChasisPruebasSubsystem(HardwareMap hardwareMap){

        this.heading = heading;

        fl_motor = new Motor(hardwareMap, "FLMotor");
        fr_motor = new Motor(hardwareMap, "FRMotor");
        bl_motor = new Motor(hardwareMap, "BLMotor");
        br_motor = new Motor(hardwareMap, "BRMotor");

        fl_motor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        fr_motor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        bl_motor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        br_motor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

        fl_motor.setInverted(true);
        fr_motor.setInverted(false);
        bl_motor.setInverted(true);
        br_motor.setInverted(false);

    }

    public void potencia(double LY, double RY){
        fl_motor.set(LY);
        fr_motor.set(-RY);
        bl_motor.set(LY);
        br_motor.set(-RY);
    }
    public void stop() {
        fl_motor.stopMotor();
        fr_motor.stopMotor();
        bl_motor.stopMotor();
        br_motor.stopMotor();
    }

    @Override
    public void periodic() {
    }
}