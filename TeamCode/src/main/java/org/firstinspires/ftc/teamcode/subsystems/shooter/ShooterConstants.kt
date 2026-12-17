package org.firstinspires.ftc.teamcode.subsystems.shooter

import com.qualcomm.robotcore.hardware.PIDCoefficients
import com.seattlesolvers.solverslib.controller.wpilibcontroller.SimpleMotorFeedforward
import com.seattlesolvers.solverslib.hardware.motors.Motor
import org.firstinspires.ftc.teamcode.utils.configurations.OpMotorExConfiguration
import org.firstinspires.ftc.teamcode.utils.devices.configurations.genericConfigurations.GenericMotorConfiguration
import org.firstinspires.ftc.teamcode.utils.devices.configurations.motorControlModeConfiguration.MotorPercentageModeConfiguration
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
        var targetRPM = 6000.0
        @JvmField
        var PID = PIDCoefficients(1.5, 0.0, 0.2)
        @JvmField
        var feedforward = SimpleMotorFeedforward(0.0, 0.5, 0.0)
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

        private val leftControlConfiguration = MotorVelocityModeConfiguration()
            .withVelocityCoefficients(Tuneables.PID)
            .withFeedforwardCoefficients(Tuneables.feedforward)

        private val rightControlConfiguration = MotorVelocityModeConfiguration()
            .withVelocityCoefficients(Tuneables.PID)
            .withFeedforwardCoefficients(Tuneables.feedforward)

        val leftConfiguration = OpMotorExConfiguration(
            leftMotorConfiguration,
            leftControlConfiguration
        )
        val rightConfiguration = OpMotorExConfiguration(
            rightMotorConfiguration,
            rightControlConfiguration
        )
    }
}