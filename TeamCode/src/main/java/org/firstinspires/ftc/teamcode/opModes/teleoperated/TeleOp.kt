package org.firstinspires.ftc.teamcode.opModes.teleoperated

import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import org.firstinspires.ftc.teamcode.TeleOpMode
import org.firstinspires.ftc.teamcode.utils.Alliance

@TeleOp(group = "TeleOp", name = Alliance.BLUE_TELEOP_NAME)
class TeleOpBlue: TeleOpMode(Alliance.BLUE)

@TeleOp(group = "TeleOp", name = Alliance.RED_TELEOP_NAME)
class TeleOpRed: TeleOpMode(Alliance.RED)