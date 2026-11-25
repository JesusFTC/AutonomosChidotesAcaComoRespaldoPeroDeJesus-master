package org.firstinspires.ftc.teamcode.Intake;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Shooter.ShooterSubsystem;


public class IntakeCommand extends CommandBase {
    private final IntakeSubsystem intakeSubsystem;
    private final ShooterSubsystem shooterSubsystem;
    GamepadEx gamepadEx;
    boolean crono = false;
    boolean isInverted;
    ElapsedTime timer;

    public IntakeCommand(IntakeSubsystem intakeSubsystem,ShooterSubsystem shooterSubsystem, GamepadEx gamepadEx, boolean isinverted) {
        this.intakeSubsystem = intakeSubsystem;
        this.shooterSubsystem = shooterSubsystem;
        this.gamepadEx = gamepadEx;
        this.isInverted = isinverted;
        timer = new ElapsedTime();
        addRequirements(intakeSubsystem,shooterSubsystem);
    }


    @Override
    public void initialize() {}

    @Override
    public void execute(){
        if (!isInverted) {
            if (gamepadEx.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER) < 0.1 && !crono) {
                timer.reset();
                timer.startTime();
                crono = true;
            }
            if (crono) {
                intakeSubsystem.reverse();
            } else {
                intakeSubsystem.start();
                shooterSubsystem.disablePID();
                shooterSubsystem.setManualPower(-0.6);
            }
        }
        if(isInverted){
            intakeSubsystem.reverse();
            shooterSubsystem.setManualPower(-0.6);
            timer.reset();
        }
    }
    @Override
    public void end(boolean interrupted) {
        timer.reset();
        intakeSubsystem.stop();
        shooterSubsystem.disablePID();
        shooterSubsystem.setManualPower(0);
        crono = false;
    }

    @Override
    public boolean isFinished() {
        return timer.milliseconds() >= 100 && crono;
    }

}
