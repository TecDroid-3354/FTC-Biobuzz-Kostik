package org.firstinspires.ftc.teamcode.subsystems.shooter

import com.seattlesolvers.solverslib.hardware.motors.Motor
import org.firstinspires.ftc.teamcode.utils.configurations.OpMotorExConfiguration
import org.firstinspires.ftc.teamcode.utils.devices.configurations.genericConfigurations.GenericMotorConfiguration
import org.firstinspires.ftc.teamcode.utils.devices.configurations.motorControlModeConfiguration.MotorPercentageModeConfiguration

object ShooterConstants {

    object Identification {
        val leftMotorID = "leftShooterMotor"
        val rightMotorID = "rightShooterMotor"
    }

    object Tuneables {
        @JvmField
        val gearRatio = 1.0
        @JvmField
        val ticksPerRev = 28.0
        @JvmField
        var targetRPM = 6000.0
        const val nominalMaxRPM = 6000.0
        const val maxPower = 1.0
        @JvmField
        var inverted = false
        val zeroPowerBehavior = Motor.ZeroPowerBehavior.FLOAT
    }

    object Configuration {
        private val leftMotorConfiguration = GenericMotorConfiguration()
            .withInverted(Tuneables.inverted)
            .withGearRatio(Tuneables.gearRatio)
            .withTicksPerRev(Tuneables.ticksPerRev)
            .withZeroPowerBehavior(Tuneables.zeroPowerBehavior)

        private val rightMotorConfiguration = GenericMotorConfiguration()
            .withInverted(Tuneables.inverted)
            .withGearRatio(Tuneables.gearRatio)
            .withTicksPerRev(Tuneables.ticksPerRev)
            .withZeroPowerBehavior(Tuneables.zeroPowerBehavior)

        private val leftControlConfiguration = MotorPercentageModeConfiguration()
            .withMaxPower(Tuneables.maxPower)

        private val rightControlConfiguration = MotorPercentageModeConfiguration()
            .withMaxPower(Tuneables.maxPower)

        val leftConfiguration = OpMotorExConfiguration(
            leftMotorConfiguration,
            leftControlConfiguration
        )
        val rightConfiguration = OpMotorExConfiguration(
            rightMotorConfiguration,
            rightControlConfiguration
        )
    }

    object Control {
        const val ForwardMultiplier = 1.0
        const val TurnMultiplier = 1.0
    }
}