package org.firstinspires.ftc.teamcode.subsystems.turret

import com.bylazar.telemetry.TelemetryManager
import com.qualcomm.robotcore.hardware.AnalogInput
import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.RunCommand
import com.seattlesolvers.solverslib.command.Subsystem
import com.seattlesolvers.solverslib.geometry.Rotation2d
import com.seattlesolvers.solverslib.util.Debouncer
import com.seattlesolvers.solverslib.util.MathUtils
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit.normalizeDegrees
import org.firstinspires.ftc.teamcode.constants.SubsystemLimits
import org.firstinspires.ftc.teamcode.constants.SubsystemPresetTargets
import org.firstinspires.ftc.teamcode.constants.SubsystemTolerances
import org.firstinspires.ftc.teamcode.utils.devices.OpServoEx
import org.firstinspires.ftc.teamcode.utils.units.Angle
import java.util.function.Supplier
import kotlin.math.abs

class Turret(private var hardwareMap: HardwareMap) : Subsystem {
    private lateinit var leftTurretServo : OpServoEx
    private lateinit var rightTurretServo : OpServoEx
    private lateinit var turretEncoder : AnalogInput

    private var turretTargetAngle: Angle = Angle()

    private var turretAngle: Angle = Angle()

    private var configurableTurretAngle: Angle = Angle()

    private val atTargetDebouncer: Debouncer = Debouncer(0.06, Debouncer.DebounceType.Both)

    init {
        configureServos()
    }

    /** Runs every cycle */
    override fun periodic() {
        turretAngle = readEncoderAngle()
//
//        if (configurableTurretAngle.degrees.equals(SubsystemConfigurableTargets.TURRET_CONFIGURABLE_DEGREES).not()) {
//            updateTurretConfigurableAngle(SubsystemConfigurableTargets.TURRET_CONFIGURABLE_DEGREES)
//        }
    }

    private fun Angle.correctTurretZero(): Angle {
        val bumpedAngle = this.plus(Angle.fromRadians(Math.PI))
        val normalizedAngle = normalizeDegrees(bumpedAngle.degrees)

        return Angle.fromDegrees(normalizedAngle)
    }

    private fun updateTurretConfigurableAngle(newTurretConfigurableAngleDeg: Double) {
        configurableTurretAngle = Angle.fromDegrees(newTurretConfigurableAngleDeg)
    }


    fun setTurretZeroAngle(): Runnable {
        return {
            turretTargetAngle = SubsystemPresetTargets.TURRET_HOME_ANGLE

            rightTurretServo.setServoPosition(SubsystemPresetTargets.TURRET_HOME_ANGLE.correctTurretZero(),
                SubsystemLimits.TURRET_ANGLE_LIMITS, TurretConstants.Tunable.GEAR_RATIO)
            leftTurretServo.setServoPosition(SubsystemPresetTargets.TURRET_HOME_ANGLE.correctTurretZero(),
                SubsystemLimits.TURRET_ANGLE_LIMITS, TurretConstants.Tunable.GEAR_RATIO)
        }
    }

    fun setTurretConfigurableAngle(): Runnable {
        return {
            val clampedAngleDeg = MathUtils.clamp(configurableTurretAngle.degrees, SubsystemLimits.TURRET_ANGLE_LIMITS.start.degrees,
                SubsystemLimits.TURRET_ANGLE_LIMITS.endInclusive.degrees)
            turretTargetAngle = Angle.fromDegrees(clampedAngleDeg)

            rightTurretServo.setServoPosition(configurableTurretAngle.correctTurretZero(),
                SubsystemLimits.TURRET_ANGLE_LIMITS, TurretConstants.Tunable.GEAR_RATIO)
            leftTurretServo.setServoPosition(configurableTurretAngle.correctTurretZero(),
                SubsystemLimits.TURRET_ANGLE_LIMITS, TurretConstants.Tunable.GEAR_RATIO)
        }
    }

    private fun setTurretCalculatedAngle(turretCalculatedAngle: Angle): Runnable {
        return {
            val clampedAngleDeg = MathUtils.clamp(turretCalculatedAngle.degrees, SubsystemLimits.TURRET_ANGLE_LIMITS.start.degrees,
                SubsystemLimits.TURRET_ANGLE_LIMITS.endInclusive.degrees)
            turretTargetAngle = Angle.fromDegrees(clampedAngleDeg)

            rightTurretServo.setServoPosition(turretCalculatedAngle.correctTurretZero(),
                SubsystemLimits.TURRET_ANGLE_LIMITS, TurretConstants.Tunable.GEAR_RATIO)
            leftTurretServo.setServoPosition(turretCalculatedAngle.correctTurretZero(),
                SubsystemLimits.TURRET_ANGLE_LIMITS, TurretConstants.Tunable.GEAR_RATIO)
        }
    }

    fun setTurretCalculatedAngleCMD(chassisRelativeTargetAngle: Supplier<Rotation2d>, chassisCurrentRotation: Supplier<Rotation2d>): Command {
        return RunCommand({
            val turretCalculatedAngle =
                calculateTurretAngle(chassisRelativeTargetAngle.get(), chassisCurrentRotation.get())
            setTurretCalculatedAngle(turretCalculatedAngle).run()
        }, this)
    }

    private fun calculateTurretAngle(chassisRelativeTargetAngle: Rotation2d, chassisCurrentRotation: Rotation2d): Angle {
        val turretTargetAngle = chassisRelativeTargetAngle.minus(chassisCurrentRotation)
        val normalizedAngle = normalizeDegrees(turretTargetAngle.degrees)

        return Angle.fromDegrees(normalizedAngle)
    }

    fun getIsAtTarget(): Boolean {
        val withinTolerance = abs(
            (turretTargetAngle.minus(getTurretAbsoluteAngle())).degrees
        ) < SubsystemTolerances.TURRET_ANGLE_TOLERANCE.degrees

        return atTargetDebouncer.calculate(withinTolerance)
    }

    fun getTurretAbsoluteAngle(): Angle { return turretAngle }

    private fun readEncoderAngle(): Angle {
        val currentAngle = (turretEncoder.voltage / TurretConstants.Configuration.MAX_VOLTAGE.volts) *
                (if (TurretConstants.Tunable.IS_LEFT_SERVO_INVERTED) -360.0 else 360.0)
        val transformedAngle = currentAngle - TurretConstants.Tunable.TURRET_ENCODER_ANGLE_OFFSET.degrees
        return Angle.fromDegrees(normalizeDegrees(transformedAngle))
    }

    // Log useful values
    fun log(telemetry: TelemetryManager) {
        telemetry.addLine("Turret")
        telemetry.addData("Turret Angle Degrees", getTurretAbsoluteAngle().degrees * TurretConstants.Tunable.GEAR_RATIO)
        telemetry.addData("Turret Target Angle Degrees", turretTargetAngle.degrees)
        telemetry.addData("Turret at target", getIsAtTarget())
    }


    private fun configureServos(){
        leftTurretServo = OpServoEx(hardwareMap, TurretConstants.Identification.TURRET_LEFT_SERVO_ID)
        rightTurretServo = OpServoEx(hardwareMap, TurretConstants.Identification.TURRET_RIGHT_SERVO_ID)

        leftTurretServo.applyConfiguration(TurretConstants.Configuration.leftServoConfig)
        rightTurretServo.applyConfiguration(TurretConstants.Configuration.rightServoConfig)

        turretEncoder = hardwareMap.get(AnalogInput::class.java, TurretConstants.Identification.TURRET_ABSOLUTE_ID)
    }
}