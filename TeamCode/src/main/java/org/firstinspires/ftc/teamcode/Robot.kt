package org.firstinspires.ftc.teamcode

import com.bylazar.telemetry.TelemetryManager
import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SequentialCommandGroup
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.subsystems.arm.Arm
import org.firstinspires.ftc.teamcode.subsystems.mecanum.Mecanum
import org.firstinspires.ftc.teamcode.systems.Superstructure
import org.firstinspires.ftc.teamcode.subsystems.lid.Lid
import org.firstinspires.ftc.teamcode.utils.Alliance
import org.firstinspires.ftc.teamcode.utils.TecDroidRobot
import org.firstinspires.ftc.teamcode.utils.extensions.b
import org.firstinspires.ftc.teamcode.utils.extensions.leftBumper
import org.firstinspires.ftc.teamcode.utils.extensions.onTrue
import org.firstinspires.ftc.teamcode.utils.extensions.x

class Robot(
    alliance: Alliance,
    hardwareMap: HardwareMap,
    private val controller: GamepadEx,
    private val telemetry: Telemetry
): TecDroidRobot(hardwareMap) {

    /* Subsystem/Superstructure Declaration */
        lateinit var superstructure: Superstructure
        lateinit var chassis : Mecanum
    private val arm = Arm(hardwareMap)
    private val lid = Lid(hardwareMap)

    init {
        //Initialize your subsystem/superstructure
    }

    override fun preAuto(command: Command) {
        // Runs before clicking the play button on auto but after the init
    }

    /**
     * Runs once when init is pressed during auto.
     * Initialize auto commands and set STARTING pose.
     */
    override fun initAuto(startingPose: Pose) {

    }

    /* Runs indefinitely after the init button on the DS is pressed. Stops when play button is pressed */
    override fun initLoop() {}

    /**
     * Runs once before the main loop of the robot [loop]
     */
    override fun preTeleOp() {
        //superstructure.preTeleop().run()
    }

    /* Initialize your teleop controller commands here */
    // Robot.kt
    override fun initTeleOp(autoEndPose: Pose) {
        //Set pose and default commands


        // Configure Control Bindings
        configureBindings()
    }

    /**
     * Runs periodically, useful for updating variables or configurables.
     */
    override fun loop() {}

    /**
     * Runs once on the end of OpModes.
     */
    override fun onEnd() {
    }

    /**
     * Runs inside the main loop of the robot. Print telemetry ONLY.
     */
    override fun printTelemetry(telemetryManager: TelemetryManager) {
        // Add here your telemetry. telemetryManager.addData("Name", variable)
        telemetryManager.update()
    }

    /* Common method to follow any path */
    override fun followPathCMD(path: Path, holdEnd: Boolean, maxPower: Double): Command {
        return InstantCommand(TODO()) // Replace with a function that returns FollowPathCommand() from your mecanum file
    }

    /**
     * Write here your controller.button() commands.
     */
    override fun configureBindings() {
        controller.x().onTrue(superstructure.toggleArmCMD())
    }
}