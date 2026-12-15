package org.firstinspires.ftc.teamcode.opModes.autonomous

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import org.firstinspires.ftc.teamcode.autonomous.autos.twoTipPathBuilder
import org.firstinspires.ftc.teamcode.utils.Alliance

@Autonomous(group = "Autonomous", name = "Two Tip Path From Flower - Red", preselectTeleOp = Alliance.RED_TELEOP_NAME)
class twoTipPathFlowerAutoRED: twoTipPathBuilder(Alliance.RED)

