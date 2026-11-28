package org.firstinspires.ftc.teamcode.Camera;

import com.qualcomm.hardware.dfrobot.HuskyLens;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class CamaraSubsystem extends SubsystemBase {
    private HuskyLens huskyLens;
    private Telemetry telemetria;
    private int aprilValue = 0;

    public CamaraSubsystem(HardwareMap hwMap, Telemetry telemetry){
        this.telemetria = telemetry;
        huskyLens = hwMap.get(HuskyLens.class, "huskylens");
        huskyLens.selectAlgorithm(HuskyLens.Algorithm.TAG_RECOGNITION);
    }
    public int returnAprilValue(){
        return aprilValue;
    }

    @Override
    public void periodic() {
        super.periodic();

        HuskyLens.Block[] blocks = huskyLens.blocks();
        telemetria.addData("Block count", blocks.length);

        for (int i = 0; i < blocks.length; i++) {
            telemetria.addData("Block", blocks[i].toString());
            aprilValue = blocks[i].id;
            /*
             * Here inside the FOR loop, you could save or evaluate specific info for the currently recognized Bounding Box:
             * - blocks[i].width and blocks[i].height   (size of box, in pixels)
             * - blocks[i].left and blocks[i].top       (edges of box)
             * - blocks[i].x and blocks[i].y            (center location)
             * - blocks[i].id                           (Color ID)
             *
             * These values have Java type int (integer).
             */
        }
    }
}
