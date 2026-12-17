package org.firstinspires.ftc.teamcode.subsystems.arm

import org.firstinspires.ftc.teamcode.utils.units.Angle

object ArmConstants {

    object Identification {
        const val armLeftId = "leftArmServo"
        const val armRightId = "rightArmServo"
    }

    object Configuration {
        const val inverted = false
        const val servoMinDegrees = 0.0
        const val servoMaxDegrees = 180.0
    }

    object Positions {
        val initial = Angle.fromDegrees(0.0)
        val active = Angle.fromDegrees(-90.0)
    }
}