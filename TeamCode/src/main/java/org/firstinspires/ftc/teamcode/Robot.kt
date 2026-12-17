package org.firstinspires.ftc.teamcode

import com.bylazar.telemetry.TelemetryManager
import com.pedropathing.algorithm.Algorithm
import com.pedropathing.drivetrain.Drivetrain
import com.pedropathing.follower.Follower
import com.pedropathing.localization.Localizer
import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SequentialCommandGroup
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.autonomous.autos.twoTipPathBuilder
import org.firstinspires.ftc.teamcode.autonomous.pedroPathing.Constants
import org.firstinspires.ftc.teamcode.subsystems.mecanum.Mecanum
import org.firstinspires.ftc.teamcode.systems.Superstructure
import org.firstinspires.ftc.teamcode.utils.Alliance
import org.firstinspires.ftc.teamcode.utils.TecDroidRobot
import org.firstinspires.ftc.teamcode.utils.extensions.a
import org.firstinspires.ftc.teamcode.utils.extensions.b
import org.firstinspires.ftc.teamcode.utils.extensions.leftBumper
import org.firstinspires.ftc.teamcode.utils.extensions.leftTrigger
import org.firstinspires.ftc.teamcode.utils.extensions.onFalse
import org.firstinspires.ftc.teamcode.utils.extensions.onTrue
import org.firstinspires.ftc.teamcode.utils.extensions.rightBumper
import org.firstinspires.ftc.teamcode.utils.extensions.rightTrigger
import org.firstinspires.ftc.teamcode.utils.extensions.whileTrue
import org.firstinspires.ftc.teamcode.utils.extensions.x
import org.firstinspires.ftc.teamcode.utils.extensions.y

class Robot(
    alliance: Alliance,
    hardwareMap: HardwareMap,
    private val controller: GamepadEx,
    private val telemetry: Telemetry,
): TecDroidRobot(hardwareMap) {

    /* Subsystem/Superstructure Declaration */

    var superstructure: Superstructure = Superstructure(hardwareMap, telemetry)
    var follower = Constants.createFollower(hardwareMap)
    var chassis : Mecanum = Mecanum(follower, controller, alliance)

    override fun preAuto(command: Command) {
        // Runs before clicking the play button on auto but after the init
    }

    /**
     * Runs once when init is pressed during auto.
     * Initialize auto commands and set STARTING pose.
     */
    override fun initAuto(startingPose: Pose) {
        chassis.setPose(startingPose)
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
        chassis.defaultCommand = chassis.driveFollowingDriverInput()
        configureBindings()
    }
    override fun configureBindings(){

        controller.x()
            .onTrue(superstructure.toggleArmCMD())

        controller.y()
            .onTrue(superstructure.toggleLidCMD())

        controller.b()
            .onTrue(SequentialCommandGroup(
                superstructure.closeLidCMD(),
                superstructure.closeArmCMD()))

        controller.leftBumper()
            .onTrue(superstructure.outtakeCMD())
            .onFalse(superstructure.stopIntakeCMD())

        controller.leftTrigger()
            .onTrue(superstructure.intakeCMD())
            .onFalse(superstructure.stopIntakeCMD())

        controller.rightTrigger()
            .onTrue(superstructure.shootCMD())
            .onFalse(superstructure.stopShootCMD())

        controller.rightBumper()
            .whileTrue(superstructure.manualTurretCMD{controller.rightX})

        controller.a()
            .onTrue(superstructure.turretHomeCMD())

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
        telemetry.addData("Intake RPM", superstructure.intake.getMeasuredRPM())
        telemetry.addData("Indexer RPM", superstructure.indexer.getMeasuredRPM())
        telemetry.addData("leftShooter RPM", superstructure.shooter.getLeftMeasuredRPM())
        telemetry.addData("rightShooter RPM", superstructure.shooter.getRightMeasuredRPM())
        telemetry.addData("target velocity", superstructure.shooter.targetvelocity())
        telemetry.update()
    }

    /* Common method to follow any path */
    override fun followPathCMD(path: Path, holdEnd: Boolean, maxPower: Double): Command {
        return chassis.followPathCMD(path,true,1.0) // Replace with a function that returns FollowPathCommand() from your mecanum file
    }
}