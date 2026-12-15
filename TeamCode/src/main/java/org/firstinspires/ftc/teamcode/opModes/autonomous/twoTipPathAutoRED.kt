package org.firstinspires.ftc.teamcode.opModes.autonomous

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.autonomous.autos.twoTipPathBuilder
import org.firstinspires.ftc.teamcode.utils.Alliance

@Autonomous(group = "Autonomous", name = "Two tip path - RED", preselectTeleOp = Alliance.RED_TELEOP_NAME)
class twoTipPathAutoRED: twoTipPathBuilder(Alliance.RED)
