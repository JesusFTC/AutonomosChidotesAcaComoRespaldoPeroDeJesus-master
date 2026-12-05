/* ============================================================= *
 *                 Turtle Tracer — Auto-Generated                *
 *                                                               *
 *  Version: 2.7.1.                                              *
 *  Copyright (c) 2026 Matthew Allen                             *
 *                                                               *
 *  THIS FILE IS AUTO-GENERATED — DO NOT EDIT MANUALLY.          *
 *  Changes will be overwritten when regenerated.                *
 * ============================================================= */

package org.firstinspires.ftc.teamcode.Autonomous.Samples;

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
        name = "BLUE_UP_ShootUp_IntakeFlower_ShootUp_Park",
        group = "Autonomous"
)
@Configurable // Panels
public class BLUE_UP_ShootUp_IntakeFlower_ShootUp_Park extends OpMode {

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
    panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    shooterSubsystem = new ShooterSubsystem(hardwareMap);
    intakeSubsystem = new IntakeSubsystem(hardwareMap);
    intakeServoSubsystem = new IntakeServoSubsystem(hardwareMap);
    camaraSubsystem = new CamaraSubsystem(hardwareMap, telemetry);
    shooterAutonomousCommand = new ShooterAutonomousCommand(shooterSubsystem, intakeSubsystem);
    intakeAutonomousCommand = new IntakeAutonomousCommand(intakeSubsystem, shooterSubsystem);
    // ...
    panelsTelemetry.debug("Status", "Initialized");
    panelsTelemetry.update(telemetry);

    follower = Constants.create(hardwareMap);
    follower.setPose(p.of(60.250, 134.700, -90.000));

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

    public Paths(Follower follower) {
      // Max speeds are set through Constants.foresightConfig (Pedro's "Modifying Constants").
      // If the build fails with "cannot find symbol ... foresightConfig", your Constants class needs a public static ForesightConfig foresightConfig that your Follower is built from.
      line1 = line(
              p.of(60.250, 134.700, 0.0),
              p.of(60.250, 124.794, 0.0)
      ).constant(Math.toRadians(-90));

      line2 = curve(
              p.of(60.250, 124.794, 0.0),
              p.of(49.000, 121.300, 0.0),
              p.of(48.300, 128.090, 0.0)
      )
              .linear(Math.toRadians(90), Math.toRadians(90))
              .with(Constants.foresightConfig.maxVelocityConstraint.at(40.0));

      line3 = curve(
              p.of(48.300, 128.090, 0.0),
              p.of(49.000, 124.794, 0.0),
              p.of(60.250, 124.794, 0.0)
      )
              .constant(Math.toRadians(90))
              .with(Constants.foresightConfig.maxVelocityConstraint.at(20.0));

      line4 = line(
              p.of(60.250, 124.794, 0.0),
              p.of(10.280, 124.794, 0.0)
      ).constant(Math.toRadians(-90));
    }
  }

  public int autonomousPathUpdate() {
    switch (pathState) {
      case 0:
        follower.follow(paths.line1);
        setPathState(1);
        break;
      case 1:
        if (!follower.isBusy()) {
          setPathState(2);
        }
        break;
      case 2:
        setPathState(3);
        break;
      case 3:
        if (pathTimer.milliseconds() > 8000) {
          setPathState(4);
        }
        else if (camaraSubsystem.returnAprilValue() >= 1){
          setPathState(4);
        }
        break;
      case 4:
        shooterAutonomousCommand.schedule();
        setPathState(5);
        break;
      case 5:
        if (pathTimer.milliseconds() > 4000) {
          shooterAutonomousCommand.cancel();
          setPathState(6);
        }
        break;
      case 6:
        setPathState(7);
        break;
      case 7:
        if (pathTimer.milliseconds() > 500) {
          setPathState(8);
        }
        break;
      case 8:
        follower.hold(follower.pose().withHeading(1.571));
        follower.algorithm().reset();
        setPathState(9);
        break;
      case 9:
        if (
                Math.abs(
                        com.pedropathing.utils.Angle.error(follower.pose().heading(), 1.571)
                ) < 0.01
        ) {
          setPathState(10);
        }
        break;
      case 10:
        intakeAutonomousCommand.schedule();
        intakeServoSubsystem.start();
        follower.follow(paths.line2);
        setPathState(11);
        break;
      case 11:
        if (!follower.isBusy()) {
          setPathState(12);
        }
        break;
      case 12:
        setPathState(13);
        break;
      case 13:
        if (pathTimer.milliseconds() > 2500) {
          intakeAutonomousCommand.cancel();
          setPathState(14);
        }
        break;
      case 14:
        follower.follow(paths.line3);
        setPathState(15);
        break;
      case 15:
        if (!follower.isBusy()) {
          setPathState(16);
        }
        break;
      case 16:
        follower.hold(follower.pose().withHeading(-1.571));
        follower.algorithm().reset();
        setPathState(17);
        break;
      case 17:
        if (
                Math.abs(
                        com.pedropathing.utils.Angle.error(
                                follower.pose().heading(),
                                -1.571
                        )
                ) < 0.01
        ) {
          setPathState(18);
        }
        break;
      case 18:
        shooterAutonomousCommand.schedule();
        intakeServoSubsystem.stop();
        setPathState(19);
        break;
      case 19:
        if (pathTimer.milliseconds() > 4000) {
          shooterAutonomousCommand.cancel();
          setPathState(20);
        }
        break;
      case 20:
        follower.follow(paths.line4);
        setPathState(21);
        break;
      case 21:
        if (!follower.isBusy()) {
          setPathState(22);
        }
        break;
      case 22:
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
