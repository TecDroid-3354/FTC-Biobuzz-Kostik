package org.firstinspires.ftc.teamcode.utils

enum class Alliance(val multiplier: Double) {
    RED(-1.0), BLUE(1.0);

    companion object {
        const val BLUE_TELEOP_NAME = "TeleOp - Blue"
        const val RED_TELEOP_NAME = "TeleOp - Red"
    }
}