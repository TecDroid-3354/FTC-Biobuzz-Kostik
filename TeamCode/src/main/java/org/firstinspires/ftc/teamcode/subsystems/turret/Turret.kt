package org.firstinspires.ftc.teamcode.subsystems.turret

import com.bylazar.telemetry.TelemetryManager
import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.RunCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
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

class Turret(private var hardwareMap: HardwareMap) : SubsystemBase() {
    private lateinit var leftTurretServo : OpServoEx
    private lateinit var rightTurretServo : OpServoEx

    private var turretTargetAngle: Angle = Angle()
    private var turretAngle: Angle = Angle()

    private var configurableTurretAngle: Angle = Angle()

    private val atTargetDebouncer: Debouncer = Debouncer(0.06, Debouncer.DebounceType.Both)

    init {
        configureServos()
        setTurretZeroAngle().run()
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
            turretAngle = SubsystemPresetTargets.TURRET_HOME_ANGLE.correctTurretZero()
            turretTargetAngle = turretAngle
            rightTurretServo.setServoPosition(turretAngle,
                SubsystemLimits.TURRET_ANGLE_LIMITS, TurretConstants.Tunable.GEAR_RATIO)
            leftTurretServo.setServoPosition(turretAngle,
                SubsystemLimits.TURRET_ANGLE_LIMITS, TurretConstants.Tunable.GEAR_RATIO)
        }
    }

    fun setTurretZeroAngleCMD(): Command = InstantCommand(setTurretZeroAngle(), this)

    fun setTurretConfigurableAngle(): Runnable {
        return {
            val clampedAngleDeg = MathUtils.clamp(configurableTurretAngle.degrees, SubsystemLimits.TURRET_ANGLE_LIMITS.start.degrees,
                SubsystemLimits.TURRET_ANGLE_LIMITS.endInclusive.degrees)
            turretAngle = Angle.fromDegrees(clampedAngleDeg).correctTurretZero()
            turretTargetAngle = turretAngle

            rightTurretServo.setServoPosition(turretAngle,
                SubsystemLimits.TURRET_ANGLE_LIMITS, TurretConstants.Tunable.GEAR_RATIO)
            leftTurretServo.setServoPosition(turretAngle,
                SubsystemLimits.TURRET_ANGLE_LIMITS, TurretConstants.Tunable.GEAR_RATIO)
        }
    }

    private fun setTurretCalculatedAngle(turretCalculatedAngle: Angle): Runnable {
        return {
            val clampedAngleDeg = MathUtils.clamp(turretCalculatedAngle.degrees, SubsystemLimits.TURRET_ANGLE_LIMITS.start.degrees,
                SubsystemLimits.TURRET_ANGLE_LIMITS.endInclusive.degrees)
            val clampedAngle = Angle.fromDegrees(clampedAngleDeg)
            turretAngle = clampedAngle.correctTurretZero()
            turretTargetAngle = turretAngle

            rightTurretServo.setServoPosition(turretAngle,
                SubsystemLimits.TURRET_ANGLE_LIMITS, TurretConstants.Tunable.GEAR_RATIO)
            leftTurretServo.setServoPosition(turretAngle,
                SubsystemLimits.TURRET_ANGLE_LIMITS, TurretConstants.Tunable.GEAR_RATIO)
        }
    }

    fun manualControlCMD(joystickX: () -> Double): Command {
        var previousTimeNanos = 0L

        return RunCommand({
            val currentTimeNanos = System.nanoTime()
            if (previousTimeNanos == 0L) {
                previousTimeNanos = currentTimeNanos
            } else {
                val elapsedSeconds = (currentTimeNanos - previousTimeNanos) / 1_000_000_000.0
                val input = joystickX()
                if (abs(input) > TurretConstants.Tunable.MANUAL_JOYSTICK_DEADZONE) {
                    val direction = if (input > 0.0) 1.0 else -1.0
                    val target = turretAngle.plus(
                        Angle.fromDegrees(
                            direction * TurretConstants.Tunable.MANUAL_ROTATION_RATE_DEGREES_PER_SECOND *
                                elapsedSeconds
                        )
                    )
                    val clampedTarget = Angle.fromDegrees(
                        MathUtils.clamp(
                            target.degrees,
                            SubsystemLimits.TURRET_ANGLE_LIMITS.start.degrees,
                            SubsystemLimits.TURRET_ANGLE_LIMITS.endInclusive.degrees
                        )
                    )
                    turretAngle = clampedTarget
                    turretTargetAngle = clampedTarget
                    leftTurretServo.setServoPosition(
                        clampedTarget,
                        SubsystemLimits.TURRET_ANGLE_LIMITS,
                        TurretConstants.Tunable.GEAR_RATIO
                    )
                    rightTurretServo.setServoPosition(
                        clampedTarget,
                        SubsystemLimits.TURRET_ANGLE_LIMITS,
                        TurretConstants.Tunable.GEAR_RATIO
                    )
                }
                previousTimeNanos = currentTimeNanos
            }
        }, this)
    }

    fun manualControl(joystickX: Double, elapsedSeconds: Double) {
        if (abs(joystickX) <= TurretConstants.Tunable.MANUAL_JOYSTICK_DEADZONE) return

        val direction = if (joystickX > 0.0) 1.0 else -1.0
        val target = turretAngle.plus(
            Angle.fromDegrees(
                direction * TurretConstants.Tunable.MANUAL_ROTATION_RATE_DEGREES_PER_SECOND *
                    elapsedSeconds
            )
        )
        val clampedTarget = Angle.fromDegrees(
            MathUtils.clamp(
                target.degrees,
                SubsystemLimits.TURRET_ANGLE_LIMITS.start.degrees,
                SubsystemLimits.TURRET_ANGLE_LIMITS.endInclusive.degrees
            )
        )
        turretAngle = clampedTarget
        turretTargetAngle = clampedTarget
        leftTurretServo.setServoPosition(
            clampedTarget,
            SubsystemLimits.TURRET_ANGLE_LIMITS,
            TurretConstants.Tunable.GEAR_RATIO
        )
        rightTurretServo.setServoPosition(
            clampedTarget,
            SubsystemLimits.TURRET_ANGLE_LIMITS,
            TurretConstants.Tunable.GEAR_RATIO
        )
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

    // Log useful values
    fun log(telemetry: TelemetryManager) {
        telemetry.addLine("Turret")
        telemetry.addData("Estimated Turret Angle Degrees", getTurretAbsoluteAngle().degrees * TurretConstants.Tunable.GEAR_RATIO)
        telemetry.addData("Turret Target Angle Degrees", turretTargetAngle.degrees)
        telemetry.addData("Turret at target", getIsAtTarget())
    }


    private fun configureServos(){
        leftTurretServo = OpServoEx(hardwareMap, TurretConstants.Identification.TURRET_LEFT_SERVO_ID)
        rightTurretServo = OpServoEx(hardwareMap, TurretConstants.Identification.TURRET_RIGHT_SERVO_ID)

        leftTurretServo.applyConfiguration(TurretConstants.Configuration.leftServoConfig)
        rightTurretServo.applyConfiguration(TurretConstants.Configuration.rightServoConfig)

    }
}