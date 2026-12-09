package org.firstinspires.ftc.teamcode.subsystems.shooter

import com.qualcomm.robotcore.hardware.PIDCoefficients
import com.seattlesolvers.solverslib.controller.wpilibcontroller.SimpleMotorFeedforward
import com.seattlesolvers.solverslib.hardware.motors.Motor
import org.firstinspires.ftc.teamcode.utils.configurations.OpMotorExConfiguration
import org.firstinspires.ftc.teamcode.utils.devices.configurations.genericConfigurations.GenericMotorConfiguration
import org.firstinspires.ftc.teamcode.utils.devices.configurations.motorControlModeConfiguration.MotorVelocityModeConfiguration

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
        var velocityCoefficients = PIDCoefficients(1.0,0.0,0.0)
        @JvmField
        var feedForward = SimpleMotorFeedforward(1.0,0.0,0.0)
        @JvmField
        var targetRPM = 6000.0
        @JvmField
        var toleranceRPM = 100.0
        @JvmField
        var inverted = false
        val zeroPowerBehavior = Motor.ZeroPowerBehavior.FLOAT
    }

    object Configuration {
        private val leftMotorConfiguration = GenericMotorConfiguration()
            .withCachingTolerance(Tuneables.toleranceRPM)
            .withInverted(Tuneables.inverted)
            .withGearRatio(Tuneables.gearRatio)
            .withTicksPerRev(Tuneables.ticksPerRev)
            .withZeroPowerBehavior(Tuneables.zeroPowerBehavior)

        private val rightMotorConfiguration = GenericMotorConfiguration()
            .withCachingTolerance(Tuneables.toleranceRPM)
            .withInverted(Tuneables.inverted)
            .withGearRatio(Tuneables.gearRatio)
            .withTicksPerRev(Tuneables.ticksPerRev)
            .withZeroPowerBehavior(Tuneables.zeroPowerBehavior)

        val leftGenericConfiguration = MotorVelocityModeConfiguration()
            .withVelocityCoefficients(Tuneables.velocityCoefficients)
            .withFeedforwardCoefficients(Tuneables.feedForward)

        val rightGenericConfiguration = MotorVelocityModeConfiguration()
            .withVelocityCoefficients(Tuneables.velocityCoefficients)
            .withFeedforwardCoefficients(Tuneables.feedForward)

        val leftConfiguration = OpMotorExConfiguration(
            leftMotorConfiguration,
            leftGenericConfiguration
        )
        val rightConfiguration = OpMotorExConfiguration(
            rightMotorConfiguration,
            rightGenericConfiguration
        )
    }

    object Control {
        const val ForwardMultiplier = 1.0
        const val TurnMultiplier = 1.0
    }
}