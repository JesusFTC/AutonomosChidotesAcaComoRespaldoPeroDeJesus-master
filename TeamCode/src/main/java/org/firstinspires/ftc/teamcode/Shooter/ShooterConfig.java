package org.firstinspires.ftc.teamcode.Shooter;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class ShooterConfig {
    public static double kP = 0.00527; //0.0055 0.00512
    public static double kI = 0.0;
    public static double kD = 0.0;
    public static double kF = 0.000375;
    public static double targetVelocity = 2225; // ticks/seg
    public static double conditional = 2140;
}
