package org.firstinspires.ftc.teamcode.opModes.autonomous

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.autonomous.autos.AutonomousBuilderExample
import org.firstinspires.ftc.teamcode.utils.Alliance

@Autonomous(group = "Autonomous", name = "One Tip Secured - Blue", preselectTeleOp = Alliance.BLUE_TELEOP_NAME)
class OneTipSafeAutonomousBlue: AutonomousBuilderExample(Alliance.BLUE)

