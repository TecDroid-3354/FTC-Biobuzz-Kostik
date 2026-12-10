package org.firstinspires.ftc.teamcode.subsystems.lid

import com.qualcomm.robotcore.hardware.PIDFCoefficients
import org.firstinspires.ftc.teamcode.utils.devices.configurations.servoControlModeConfiguration.ServoRunToPositionModeConfiguration
import org.firstinspires.ftc.teamcode.utils.units.Angle

object LidConstants {
    object Identification {
        const val servoId = "lidservo"
        const val absoluteEncoderId = "lidservo"
    }

    object Configuration {
        const val inverted = false
        const val maxPower = 1.0
        const val gearRatio = 0.5 //TODO Reduction
        val limits = Angle.fromDegrees(0.0)..Angle.fromDegrees(90.0)
        val pidfCoefficients = PIDFCoefficients(1.0, 0.0, 0.5, 0.0)
        val positionTolerance = Angle.fromDegrees(1.0)


        val servoConfig = ServoRunToPositionModeConfiguration()
            .withInverted(inverted)
            .withMaxPower(maxPower)
            .withGearRatio(gearRatio)
            .withAbsoluteId(Identification.absoluteEncoderId)
            .withPositionLimits(limits)
            .withPIDFCoefficients(pidfCoefficients)
            .withPositionTolerance(positionTolerance)
    }

    object Positions {
        val closed = Angle.fromDegrees(0.0)
        val open = Angle.fromDegrees(90.0)
    }
}
