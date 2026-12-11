package org.firstinspires.ftc.teamcode

import com.bylazar.telemetry.TelemetryManager
import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.subsystems.mecanum.Mecanum
import org.firstinspires.ftc.teamcode.systems.Superstructure
import org.firstinspires.ftc.teamcode.utils.Alliance
import org.firstinspires.ftc.teamcode.utils.TecDroidRobot

class Robot(
    alliance: Alliance,
    hardwareMap: HardwareMap,
    private val controller: GamepadEx,
    private val telemetry: Telemetry
): TecDroidRobot(hardwareMap) {

    /* Subsystem/Superstructure Declaration */
        lateinit var superstructure: Superstructure
        lateinit var chassis : Mecanum
        private var previousX = false
        private var previousLeftBumper = false
        private var previousB = false
        private var previousOuttake = false
        private var previousRightTrigger = false
        private var previousLoopTimeNanos = 0L

    init {
        superstructure = Superstructure(hardwareMap, telemetry)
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
    }

    /**
     * Runs periodically, useful for updating variables or configurables.
     */
    override fun loop() {
        val gamepad = controller.gamepad
        val leftTrigger = gamepad.left_trigger > 0.1f
        val leftBumper = gamepad.left_bumper
        val rightTrigger = gamepad.right_trigger > 0.1f

        if (gamepad.x && !previousX) {
            superstructure.toggleArm()
        }
        if (leftBumper && !previousLeftBumper && !leftTrigger) {
            superstructure.toggleLid()
        }
        if (gamepad.b && !previousB) {
            superstructure.closeLid()
            superstructure.closeArm()
        }

        val outtake = leftTrigger && leftBumper
        when {
            outtake -> {
                if (!previousOuttake) superstructure.closeLid()
                superstructure.runOuttake()
            }
            leftTrigger -> superstructure.runIntake()
            else -> superstructure.stopIntake()
        }
        previousOuttake = outtake

        if (rightTrigger != previousRightTrigger) {
            superstructure.setShooterEnabled(rightTrigger)
            previousRightTrigger = rightTrigger
        }

        val currentTimeNanos = System.nanoTime()
        if (rightTrigger && previousLoopTimeNanos != 0L) {
            val elapsedSeconds = ((currentTimeNanos - previousLoopTimeNanos) / 1_000_000_000.0)
                .coerceIn(0.0, 0.1)
            superstructure.moveTurret(gamepad.left_stick_x.toDouble(), elapsedSeconds)
        }
        previousLoopTimeNanos = currentTimeNanos

        previousX = gamepad.x
        previousLeftBumper = leftBumper
        previousB = gamepad.b
    }

    override fun run() {
        super.run()
        loop()
    }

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
    override fun configureBindings() {}
}