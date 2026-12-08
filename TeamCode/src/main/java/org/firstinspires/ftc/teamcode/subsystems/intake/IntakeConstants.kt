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
        val IS_MOTOR_INVERTED = false
        @JvmField
        val GEAR_RATIO = 1.0
        @JvmField
        val ZERO_POWER_BEHAVIOR = Motor.ZeroPowerBehavior.FLOAT
        @JvmField
        val TICKS_PER_REVOLUTION = 28.0
        @JvmField
        val PIDF = PIDFCoefficients(1.0, 0.0, 0.2, 0.7)
        @JvmField
        val MAX_POWER = 6000.0
    }

    object Configuration {
        private val genericConfig = GenericMotorConfiguration()
            .withInverted(Tunables.IS_MOTOR_INVERTED)
            .withGearRatio(Tunables.GEAR_RATIO)
            .withTicksPerRev(Tunables.TICKS_PER_REVOLUTION)
            .withZeroPowerBehavior(Tunables.ZERO_POWER_BEHAVIOR)

        private
        val controlConfig = MotorPercentageModeConfiguration()
            .withMaxPower(Tunables.MAX_POWER)

        val config = OpMotorExConfiguration()
            .withGenericMotorConfiguration(genericConfig)
            .withControlModeConfiguration(controlConfig)
    }
}