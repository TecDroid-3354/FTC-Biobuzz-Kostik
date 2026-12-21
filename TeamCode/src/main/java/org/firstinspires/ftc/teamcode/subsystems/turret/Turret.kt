package org.firstinspires.ftc.teamcode.subsystems.turret

import com.bylazar.telemetry.TelemetryManager
import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.RunCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import com.seattlesolvers.solverslib.geometry.Rotation2d
import com.seattlesolvers.solverslib.util.MathUtils
import org.firstinspires.ftc.teamcode.utils.devices.OpServoEx
import org.firstinspires.ftc.teamcode.utils.units.Angle
import java.util.function.Supplier
import kotlin.math.abs
import kotlin.math.atan2

class Turret(private var hardwareMap: HardwareMap) : SubsystemBase() {
    private lateinit var leftTurretServo : OpServoEx
    private lateinit var rightTurretServo : OpServoEx
    private var turretAngle: Angle = Angle()

    init {
        configureServos()
    }

    fun getTurretAngle(targetX: Double, targetY: Double, chassisX: Double, chassisY: Double): Double{

        val turretToTargetX = targetX.minus(chassisX)
        val turretToTargetY = targetY.minus(chassisY)

        val targetAngle = atan2(turretToTargetY,turretToTargetX)

        return targetAngle
    }

    fun setTurretAngle(targetX: Double, targetY: Double, chassisX: Double, chassisY: Double) {
        turretAngle = Angle.fromDegrees(getTurretAngle(targetX, targetY, chassisX, chassisY))

        leftTurretServo.setServoPosition(turretAngle, TurretConstants.Tunable.turretServosRange,
            TurretConstants.Tunable.GEAR_RATIO)

        rightTurretServo.setServoPosition(turretAngle, TurretConstants.Tunable.turretServosRange,
            TurretConstants.Tunable.GEAR_RATIO)
    }

    //TODO define target and chassis x & y points
    fun setTurretAngleCMD(targetX: Double, targetY: Double, chassisX: Double, chassisY: Double): Command{
        return RunCommand({setTurretAngle(targetX, targetY, chassisX, chassisY)})
    }

    //TODO set up periodic function for the turret to constantly change its angle
    override fun periodic() {}

    private fun configureServos(){
        leftTurretServo = OpServoEx(hardwareMap, TurretConstants.Identification.TURRET_LEFT_SERVO_ID)
        rightTurretServo = OpServoEx(hardwareMap, TurretConstants.Identification.TURRET_RIGHT_SERVO_ID)

        leftTurretServo.applyConfiguration(TurretConstants.Configuration.leftServoConfig)
        rightTurretServo.applyConfiguration(TurretConstants.Configuration.rightServoConfig)

    }

    private fun setTurretAngleZero(){
        turretAngle = Angle.fromDegrees(0.0)
    }

    fun setTurretAngleZeroCMD(): Command{
        return InstantCommand({setTurretAngleZero()},this)
    }


    // Log useful values
    /* fun log(telemetry: TelemetryManager) {
        telemetry.addLine("Turret")
        telemetry.addData("Estimated Turret Angle Degrees", getTurretAbsoluteAngle().degrees * TurretConstants.Tunable.GEAR_RATIO)
        telemetry.addData("Turret Target Angle Degrees", turretTargetAngle.degrees)
        telemetry.addData("Turret at target", getIsAtTarget())
    } */
}