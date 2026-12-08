package org.firstinspires.ftc.teamcode

import com.pedropathing.math.Pose
import com.seattlesolvers.solverslib.command.CommandOpMode
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import org.firstinspires.ftc.teamcode.utils.Alliance
import org.firstinspires.ftc.teamcode.utils.autonomous.PoseStorage
import org.firstinspires.ftc.teamcode.utils.panels.PanelsFieldDrawer

open class TeleOpMode(val alliance: Alliance): CommandOpMode() {
    lateinit var controller: GamepadEx
    lateinit var robot: Robot
    private lateinit var fieldDrawer: PanelsFieldDrawer

    override fun initialize() {
        super.reset()
        // Diagnostic: verify PoseStorage before Robot/Follower is created
        telemetry.addData("Loaded Auto Pose", PoseStorage.autonomousEndPose)
        telemetry.update()

        controller = GamepadEx(gamepad1)
        robot = Robot(alliance, hardwareMap, controller, telemetry)

        val startPose = PoseStorage.autonomousEndPose ?: Pose(1.0, 0.0, 0.0)
        robot.initTeleOp(startPose)
        fieldDrawer = PanelsFieldDrawer().init().setStartPose(startPose)
    }

    override fun initialize_loop() {
        robot.initLoop()
        fieldDrawer.updateInit()
    }

    override fun preRun() {
        PoseStorage.autonomousEndPose?.let {  }
        robot.preTeleOp()
    }

    override fun run() {
        robot.run()
        robot.printTelemetry(robot.pTelemetry)
        /**
         * The superstructure must have a follower in order to dray its position on Panels.
         * */

         //fieldDrawer.update( robot.superstructure.follower)
    }

    override fun end() {}
}