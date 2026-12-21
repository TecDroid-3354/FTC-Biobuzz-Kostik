package org.firstinspires.ftc.teamcode.subsystems.turret

import com.seattlesolvers.solverslib.hardware.motors.Motor
import org.firstinspires.ftc.teamcode.utils.devices.configurations.servoControlModeConfiguration.ServoPositionModeConfiguration
import org.firstinspires.ftc.teamcode.utils.units.Angle

object TurretConstants {
    object Identification {
        const val TURRET_LEFT_SERVO_ID = "turretLeftServo"
        const val TURRET_RIGHT_SERVO_ID = "turretRightServo"
        const val TURRET_ENCODER_ID = "turretEncoder"
    }

    object Tunable {
        //TODO correct to actual values, ask someone in design
        @JvmField
        val IS_LEFT_SERVO_INVERTED = false

        @JvmField
        val IS_RIGHT_SERVO_INVERTED = true

        @JvmField
        val GEAR_RATIO = 4.576

        @JvmField
        val ZERO_POWER_BEHAVIOUR = Motor.ZeroPowerBehavior.BRAKE

        val turretServosRange = Angle.fromDegrees(-160.0)..Angle.fromDegrees(160.0)
    }

    object Configuration {
        val leftServoConfig = ServoPositionModeConfiguration()
            .withInverted(Tunable.IS_LEFT_SERVO_INVERTED)
            .withRange(Tunable.turretServosRange)

        val rightServoConfig = ServoPositionModeConfiguration()
            .withInverted(Tunable.IS_RIGHT_SERVO_INVERTED)
            .withRange(Tunable.turretServosRange)
    }
}