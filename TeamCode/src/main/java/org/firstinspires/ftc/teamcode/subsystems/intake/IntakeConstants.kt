package org.firstinspires.ftc.teamcode.subsystems.intake

import com.qualcomm.robotcore.hardware.PIDFCoefficients
import com.seattlesolvers.solverslib.hardware.motors.Motor
import org.firstinspires.ftc.teamcode.utils.configurations.OpMotorExConfiguration
import org.firstinspires.ftc.teamcode.utils.devices.configurations.genericConfigurations.GenericMotorConfiguration
import org.firstinspires.ftc.teamcode.utils.devices.configurations.motorControlModeConfiguration.MotorPercentageModeConfiguration

object IntakeConstants {
    object Identification {
        val INTAKE_MOTOR_ID = "intakeMotor"
    }

    object Tunables {
        @JvmField
        val isMotorInverted = false
        @JvmField
        val gearRatio = 1.0
        @JvmField
        val zeroPowerBehavior = Motor.ZeroPowerBehavior.FLOAT
        @JvmField
        val ticksPerRevolution = 28.0
        @JvmField
        val PIDF = PIDFCoefficients(1.0, 0.0, 0.2, 0.7)
        @JvmField
        val maxPower = 6000.0
    }

    object Configuration {
        private val genericConfig = GenericMotorConfiguration()
            .withInverted(Tunables.isMotorInverted)
            .withGearRatio(Tunables.gearRatio)
            .withTicksPerRev(Tunables.ticksPerRevolution)
            .withZeroPowerBehavior(Tunables.zeroPowerBehavior)

        private val controlConfig = MotorPercentageModeConfiguration()
            .withMaxPower(Tunables.maxPower)

        val config = OpMotorExConfiguration()
            .withGenericMotorConfiguration(genericConfig)
            .withControlModeConfiguration(controlConfig)
    }
}