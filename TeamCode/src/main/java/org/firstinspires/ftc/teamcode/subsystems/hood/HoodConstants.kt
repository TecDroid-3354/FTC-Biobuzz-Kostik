package org.firstinspires.ftc.teamcode.subsystems.hood

import org.firstinspires.ftc.teamcode.utils.devices.configurations.servoControlModeConfiguration.ServoPositionModeConfiguration
import org.firstinspires.ftc.teamcode.utils.units.Angle

object HoodConstants {
    object Identification {
        const val servoId = "hoodServo" // la otra opcion era trex_1
    }

    object Configuration {
        const val inverted = false
        const val gearRatio = 1.0
        val limits = Angle.fromDegrees(0.0)..Angle.fromDegrees(90.0)

        val servoConfig = ServoPositionModeConfiguration()
            .withInverted(inverted)
            .withRange(limits)
    }

    object Positions {
        // Adjust these angles to match the hood's mechanically calibrated positions.
        val initial = Angle.fromDegrees(0.0)
        val shooting = Angle.fromDegrees(45.0) // esto lo puedo cambiaar bueno realmente todo a preferencia del driver
    }
}
