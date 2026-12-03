package org.firstinspires.ftc.teamcode.Shooter;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class ShooterConfig {
    public static double kP = 0.0068; //0.0055 0.00512
    public static double kI = 0.0;
    public static double kD = 0.0;
    public static double targetVelocity = 2170; // ticks/seg
    public static double conditional = 2160;
}
