package org.firstinspires.ftc.teamcode.subsystems.turret

import com.seattlesolvers.solverslib.hardware.motors.Motor
import org.firstinspires.ftc.teamcode.subsystems.intake.IntakeConstants
import org.firstinspires.ftc.teamcode.utils.devices.configurations.genericConfigurations.GenericMotorConfiguration
import org.firstinspires.ftc.teamcode.utils.devices.configurations.servoControlModeConfiguration.ServoPositionModeConfiguration
import org.firstinspires.ftc.teamcode.utils.units.Angle
import org.firstinspires.ftc.teamcode.utils.units.Voltage

object TurretConstants {
    object Identification {
        const val TURRET_LEFT_SERVO_ID = "turretLeftServo"
        const val TURRET_RIGHT_SERVO_ID = "turretRightServo"
        const val TURRET_ABSOLUTE_ID = "turretAbs"
    }

    object Tunable {
        //TODO correct to actual values, ask someone in design
        @JvmField
        val IS_LEFT_SERVO_INVERTED = false

        @JvmField
        val IS_RIGHT_SERVO_INVERTED = true

        @JvmField
        val GEAR_RATIO = 1.0

        @JvmField
        val ZERO_POWER_BEHAVIOUR = Motor.ZeroPowerBehavior.BRAKE

        val TURRET_ENCODER_ANGLE_OFFSET = Angle.fromDegrees(0.0)

        val turretServosRange = Angle.fromDegrees(-158.18)..Angle.fromDegrees(156.54)
    }

    object Configuration {
        val MAX_VOLTAGE = Voltage(3.3)

        val leftServoConfig = ServoPositionModeConfiguration()
            .withInverted(Tunable.IS_LEFT_SERVO_INVERTED)
            .withRange(Tunable.turretServosRange)

        val rightServoConfig = ServoPositionModeConfiguration()
            .withInverted(Tunable.IS_RIGHT_SERVO_INVERTED)
            .withRange(Tunable.turretServosRange)
    }
}