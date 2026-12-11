package org.firstinspires.ftc.teamcode.subsystems.lid

import org.firstinspires.ftc.teamcode.utils.units.Angle

object LidConstants {
    object Identification {
        const val servoId = "lidServo"
    }

    object Configuration {
        const val inverted = false
        const val servoMinDegrees = 0.0
        const val servoMaxDegrees = 180.0
    }

    object Positions {
        val closed = Angle.fromDegrees(0.0)
        val open = Angle.fromDegrees(90.0)
    }
}
