package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Camera.CamaraSubsystem;
import org.firstinspires.ftc.teamcode.Chasis.ChasisCommand;
import org.firstinspires.ftc.teamcode.Chasis.ChasisSusbystem;
import org.firstinspires.ftc.teamcode.ChasisPruebas.ChasisPruebasSubsystem;
import org.firstinspires.ftc.teamcode.Intake.IntakeCommand;
import org.firstinspires.ftc.teamcode.Intake.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Intake.servo.IntakeServoCommand;
import org.firstinspires.ftc.teamcode.Intake.servo.IntakeServoSubsystem;
import org.firstinspires.ftc.teamcode.Shooter.ShooterCommand;
import org.firstinspires.ftc.teamcode.Shooter.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.pedro.Drawing;

@TeleOp
public class RobotContainer extends CommandOpMode {

    //----------------------------/Variables/----------------------

    GamepadEx driverController;
    GamepadEx mechanismController;

    ChasisSusbystem chasisSusbystem;
    ChasisPruebasSubsystem chasisPruebasSubsystem;

    IntakeSubsystem intakeSubsystem;
    ShooterSubsystem shooterSubsystem;
    IntakeServoSubsystem intakeServoSubsystem;
    ConfigureIMU configureIMU;
    CamaraSubsystem camaraSubsystem;
    Follower follower;

    @Override
    public void initialize() {

        //----------------------------/Controllers/----------------------

        driverController = new GamepadEx(gamepad1);
        mechanismController = new GamepadEx(gamepad2);

        //----------------------------/Subsystems/----------------------

        configureIMU = new ConfigureIMU(hardwareMap);
        chasisPruebasSubsystem = new ChasisPruebasSubsystem(hardwareMap);
        chasisSusbystem = new ChasisSusbystem(hardwareMap, configureIMU);

        camaraSubsystem = new CamaraSubsystem(hardwareMap, telemetry);
        intakeSubsystem = new IntakeSubsystem(hardwareMap);
        shooterSubsystem = new ShooterSubsystem(hardwareMap);
        intakeServoSubsystem = new IntakeServoSubsystem(hardwareMap);

        Drawing.init();
        follower = Constants.create(hardwareMap);
        follower.setPose(new Pose(60.00, 9.639, 0));

        telemetry.update();

        //----------------------------/Commands-Executors/----------------------

        new Trigger(() ->
                driverController.wasJustPressed(GamepadKeys.Button.X)
        ).whenActive(new InstantCommand(() -> configureIMU.resetImu()));

        new Trigger(() ->
                driverController.wasJustPressed(GamepadKeys.Button.Y)
        ).whenActive(new InstantCommand(() -> {
            boolean newState = !chasisSusbystem.isLockEnabled();
            chasisSusbystem.setLock(newState);
        }));

        chasisSusbystem.setDefaultCommand(
                new ChasisCommand(chasisSusbystem, driverController));

//        chasisPruebasSubsystem.setDefaultCommand(
//                  new ChasisPruebasCommand(chasisPruebasSubsystem, driverController));


        //----------------------------/Intake/----------------------
                new Trigger(() ->
                        driverController.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER) > 0.1
                ).whenActive(new IntakeCommand(intakeSubsystem, shooterSubsystem, driverController, false));

                new Trigger(() ->
                        driverController.getButton(GamepadKeys.Button.LEFT_BUMPER)
                ).whileActiveContinuous(new IntakeCommand(intakeSubsystem, shooterSubsystem, driverController, true));


        //----------------------------/Shooter/----------------------

//        new Trigger(() ->
//                mechanismController.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.1
//        ).whileActiveContinuous(new ShooterCommand(shooterSubsystem, intakeSubsystem, mechanismController));

        new Trigger(() ->
                  driverController.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.1
          ).whileActiveContinuous(new ShooterCommand(shooterSubsystem, intakeSubsystem, driverController));

                new InstantCommand(() -> shooterSubsystem.setTargetVelocity(0), shooterSubsystem);

        //----------------------------/Servo FLOWER/----------------------
        new Trigger(() ->
                driverController.getButton(GamepadKeys.Button.DPAD_DOWN)
        ).whenActive(new IntakeServoCommand(intakeServoSubsystem, driverController)
        );

        new Trigger(() ->
                driverController.getButton(GamepadKeys.Button.DPAD_UP)
        ).whenActive(new IntakeServoCommand(intakeServoSubsystem, driverController)
        );
    }


    //----------------------------/Telemetry/----------------------

    public void run() {
        driverController.readButtons();
        mechanismController.readButtons();

        telemetry.addData("Heading Lock", chasisSusbystem.isLockEnabled() ? "ACTIVADO" : "DESACTIVADO");
        telemetry.addData("Heading", configureIMU.getHeading(AngleUnit.DEGREES));
        telemetry.addData("RX", chasisSusbystem.getOutPID());
        telemetry.addData("Shooter RPM", shooterSubsystem.getVelocity());
        telemetry.addData("Puerto del servo", intakeServoSubsystem.getPort());
        telemetry.addData("Posición del servo Izquierdo", intakeServoSubsystem.getPositionLeft());
        telemetry.addData("Posición del servo Derecho", intakeServoSubsystem.getPositionRight());

        follower.update();
        Drawing.drawRobot(follower.pose());
        Drawing.sendPacket();

        telemetry.update();

        super.run();
    }
}