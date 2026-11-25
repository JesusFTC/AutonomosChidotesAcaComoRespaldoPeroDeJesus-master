package org.firstinspires.ftc.teamcode.ChasisPruebas;


import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

public class ChasisPruebasCommand extends CommandBase {
    private final ChasisPruebasSubsystem chasisSusbystem;
    private GamepadEx controller;

    public ChasisPruebasCommand(ChasisPruebasSubsystem subsystem, GamepadEx controller){
        this.chasisSusbystem = subsystem;
        this.controller = controller;
        addRequirements(chasisSusbystem);
    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute() {
        chasisSusbystem.potencia(controller.getLeftY(), controller.getRightY());
    }

    @Override
    public void end(boolean interrupted) {
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
