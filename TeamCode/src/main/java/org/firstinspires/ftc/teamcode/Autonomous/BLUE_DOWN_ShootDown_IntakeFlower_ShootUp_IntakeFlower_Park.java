/* ============================================================= *
 *                 Turtle Tracer — Auto-Generated                *
 *                                                               *
 *  Version: 2.7.1.                                              *
 *  Copyright (c) 2026 Matthew Allen                             *
 *                                                               *
 *  THIS FILE IS AUTO-GENERATED — DO NOT EDIT MANUALLY.          *
 *  Changes will be overwritten when regenerated.                *
 * ============================================================= */

package org.firstinspires.ftc.teamcode.Autonomous;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.api.Paths.path;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandScheduler;

import org.firstinspires.ftc.teamcode.Camera.CamaraSubsystem;
import org.firstinspires.ftc.teamcode.Intake.IntakeAutonomousCommand;
import org.firstinspires.ftc.teamcode.Intake.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Intake.servo.IntakeServoSubsystem;
import org.firstinspires.ftc.teamcode.Shooter.ShooterAutonomousCommand;
import org.firstinspires.ftc.teamcode.Shooter.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(
        name = "Primer y Segundo Tip",
        group = "Autonomous"
)
@Configurable // Panels
public class BLUE_DOWN_ShootDown_IntakeFlower_ShootUp_IntakeFlower_Park
        extends OpMode
{

  private TelemetryManager panelsTelemetry; // Panels Telemetry instance
  public Follower follower; // Pathing follower instance
  private final PoseFactory p = PoseFactory.degrees();
  private int pathState; // Current autonomous path state (state machine)
  private ElapsedTime pathTimer; // Timer for path state machine
  private Paths paths; // Paths defined in the Paths class
  ShooterSubsystem shooterSubsystem;
  IntakeSubsystem intakeSubsystem;
  ShooterAutonomousCommand shooterAutonomousCommand;
  IntakeAutonomousCommand intakeAutonomousCommand;
  IntakeServoSubsystem intakeServoSubsystem;
  CamaraSubsystem camaraSubsystem;

  @Override
  public void init() {
    CommandScheduler.getInstance().reset();
    shooterSubsystem = new ShooterSubsystem(hardwareMap);
    intakeSubsystem = new IntakeSubsystem(hardwareMap);
    intakeServoSubsystem = new IntakeServoSubsystem(hardwareMap);
    camaraSubsystem = new CamaraSubsystem(hardwareMap, telemetry);
    shooterAutonomousCommand = new ShooterAutonomousCommand(shooterSubsystem, intakeSubsystem);
    intakeAutonomousCommand = new IntakeAutonomousCommand(intakeSubsystem, shooterSubsystem);
    panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    // ...
    panelsTelemetry.debug("Status", "Initialized");
    panelsTelemetry.update(telemetry);

    follower = Constants.create(hardwareMap);
    follower.setPose(p.of(60.250, 9.400, 90.000));

    pathTimer = new ElapsedTime();
    paths = new Paths(follower); // Build paths
  }

  @Override
  public void loop() {
    CommandScheduler.getInstance().run();
    follower.update(); // Update follower
    pathState = autonomousPathUpdate(); // Update autonomous state machine

    // Log values to Panels and Driver Station
    panelsTelemetry.debug("Path State", pathState);
    panelsTelemetry.debug("X", follower.pose().x());
    panelsTelemetry.debug("Y", follower.pose().y());
    panelsTelemetry.debug("Heading", follower.pose().heading());
    panelsTelemetry.update(telemetry);
  }

  public static class Paths {

    private static final PoseFactory p = PoseFactory.degrees();
    public Path line1;
    public Path line2;
    public Path line3;
    public Path line4;
    public Path line5;
    public Path line6;
    public Path line7;

    public Paths(Follower follower) {
      // Max speeds are set through Constants.foresightConfig (Pedro's "Modifying Constants").
      // If the build fails with "cannot find symbol ... foresightConfig", your Constants class needs a public static ForesightConfig foresightConfig that your Follower is built from.
      line1 = curve(
              p.of(60.250, 9.400, 0.0),
              p.of(25.362, 25.665, 0.0),
              p.of(16.400, 48.391, 0.0)
      )
              .linear(Math.toRadians(90), Math.toRadians(180))
              .with(Constants.foresightConfig.maxVelocityConstraint.at(35.0));

      line2 = curve(
              p.of(16.400, 48.391, 0.0),
              p.of(8.231, 102.973, 0.0),
              p.of(39.023, 120.659, 0.0),
              p.of(60.250, 124.846, 0.0)
      )
              .constant(Math.toRadians(180))
              .with(Constants.foresightConfig.maxVelocityConstraint.at(35.0));

      line3 = line(p.of(60.250, 124.846, 0.0), p.of(60.250, 134.700, 0.0))
              .constant(Math.toRadians(-90))
              .with(Constants.foresightConfig.maxVelocityConstraint.at(25.0));

      line4 = line(p.of(60.250, 134.700, 0.0), p.of(60.250, 119.044, 0.0))
              .constant(Math.toRadians(-90))
              .with(Constants.foresightConfig.maxVelocityConstraint.at(35.0));

      line5 = curve(
              p.of(60.250, 119.044, 0.0),
              p.of(49.000, 117.627, 0.0),
              p.of(49.000, 131.071, 0.0)
      )
              .constant(Math.toRadians(90))
              .with(Constants.foresightConfig.maxVelocityConstraint.at(35.0));

      line6 = curve(
              p.of(49.000, 131.071, 0.0),
              p.of(38.935, 126.418, 0.0),
              p.of(30.820, 123.565, 0.0)
      )
              .linear(Math.toRadians(90), Math.toRadians(-45))
              .with(Constants.foresightConfig.maxVelocityConstraint.at(50.0));

      line7 = curve(
              p.of(30.820, 123.565, 0.0),
              p.of(17.961, 119.044, 0.0),
              p.of(10.000, 119.044, 0.0)
      )
              .linear(Math.toRadians(-50), Math.toRadians(-90))
              .with(Constants.foresightConfig.maxVelocityConstraint.at(50.0));
    }
  }

  public int autonomousPathUpdate() {
    switch (pathState) {
      case 0:
        shooterAutonomousCommand.schedule();
        setPathState(1);
        break;
      case 1:
        if (pathTimer.milliseconds() > 4000) {
          shooterAutonomousCommand.cancel();
          setPathState(2);
        }
        break;
      case 2:
        intakeServoSubsystem.start();
        follower.follow(paths.line1);
        setPathState(3);
        break;
      case 3:
        if (!follower.isBusy()) {
          setPathState(4);
        }
        break;
      case 4:
        follower.hold(follower.pose().withHeading(3.142));
        follower.algorithm().reset();
        setPathState(5);
        break;
      case 5:
        if (
                Math.abs(
                        com.pedropathing.utils.Angle.error(follower.pose().heading(), 3.142)
                ) < 0.01
        ) {
          setPathState(6);
        }
        break;
      case 6:
        setPathState(7);
        intakeAutonomousCommand.schedule();
        break;
      case 7:
        if (pathTimer.milliseconds() > 2500) {
          intakeAutonomousCommand.cancel();
          setPathState(8);
        }
        break;
      case 8:
        follower.follow(paths.line2);
        setPathState(9);
        break;
      case 9:
        if (!follower.isBusy()) {
          setPathState(10);
        }
        break;
      case 10:
        setPathState(11);
        break;
      case 11:
        if (pathTimer.milliseconds() > 500) {
          setPathState(12);
        }
        break;
      case 12:
        follower.hold(follower.pose().withHeading(-1.571));
        follower.algorithm().reset();
        setPathState(13);
        break;
      case 13:
        if (
                Math.abs(
                        com.pedropathing.utils.Angle.error(
                                follower.pose().heading(),
                                -1.571
                        )
                ) < 0.01
        ) {
          setPathState(14);
        }
        break;
      case 14:
        intakeServoSubsystem.stop();
        follower.follow(paths.line3);
        setPathState(15);
        break;
      case 15:
        if (!follower.isBusy()) {
          setPathState(16);
        }
        break;
      case 16:
        shooterAutonomousCommand.schedule();
        setPathState(17);
        break;
      case 17:
        if (pathTimer.milliseconds() > 4000) {
          shooterAutonomousCommand.cancel();
          setPathState(18);
        }
        break;
      case 18:
        follower.follow(paths.line4);
        setPathState(19);
        break;
      case 19:
        if (!follower.isBusy()) {
          setPathState(20);
        }
        break;
      case 20:
        follower.hold(follower.pose().withHeading(1.571));
        follower.algorithm().reset();
        setPathState(21);
        break;
      case 21:
        if (
                Math.abs(
                        com.pedropathing.utils.Angle.error(follower.pose().heading(), 1.571)
                ) < 0.01
        ) {
          setPathState(22);
        }
        break;
      case 22:
        intakeAutonomousCommand.schedule();
        intakeServoSubsystem.start();
        follower.follow(paths.line5);
        setPathState(23);
        break;
      case 23:
        if (!follower.isBusy()) {
          setPathState(24);
        }
        break;
      case 24:
        setPathState(25);
        break;
      case 25:
        if (pathTimer.milliseconds() > 2500) {
          shooterAutonomousCommand.cancel();
          setPathState(26);
        }
        break;
      case 26:
        follower.follow(paths.line6);
        setPathState(27);
        break;
      case 27:
        if (!follower.isBusy()) {
          intakeServoSubsystem.stop();
          setPathState(28);
        }
        break;
      case 28:
        shooterAutonomousCommand.schedule();
        setPathState(29);
        break;
      case 29:
        if (pathTimer.milliseconds() > 3000) {
          shooterAutonomousCommand.cancel();
          setPathState(30);
        }
        break;
      case 30:
        follower.follow(paths.line7);
        setPathState(31);
        break;
      case 31:
        if (!follower.isBusy()) {
          setPathState(32);
        }
        break;
      case 32:
        requestOpModeStop();
        pathState = -1;
        break;
    }
    return pathState;
  }

  public void setPathState(int pState) {
    pathState = pState;
    pathTimer.reset();
  }
}
