package org.firstinspires.ftc.teamcode.subsystems.shooter

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import org.firstinspires.ftc.teamcode.utils.devices.OpMotorEx
import kotlin.math.abs

class Shooter(hardwareMap: HardwareMap): SubsystemBase() {

    private val leftMotor = OpMotorEx(hardwareMap, ShooterConstants.Identification.leftMotorID)
    private val rightMotor = OpMotorEx(hardwareMap, ShooterConstants.Identification.rightMotorID)

    private var targetPower = 0.0

    init {
        leftMotor.applyConfigurationAndResetEncoder(
            ShooterConstants.Configuration.leftConfiguration)
        rightMotor.applyConfigurationAndResetEncoder(
            ShooterConstants.Configuration.rightConfiguration)
    }

    override fun periodic() {
        leftMotor.setPower(targetPower)
        rightMotor.setPower(targetPower)
    }

    fun shoot() {
        targetPower = (
            ShooterConstants.Tuneables.targetRPM / ShooterConstants.Tuneables.nominalMaxRPM
        ).coerceIn(0.0, ShooterConstants.Tuneables.maxPower)
    }

    fun stopShoot() {
        targetPower = 0.0
    }

    fun getLeftMeasuredRPM(): Double = leftMotor.getVelocity().get().rpm

    val targetRPM = ShooterConstants.Tuneables.targetRPM
    fun getRightMeasuredRPM(): Double = rightMotor.getVelocity().get().rpm

    fun hasReachedTargetRPM(): Boolean {
        return abs(getLeftMeasuredRPM()) >= targetRPM &&
            abs(getRightMeasuredRPM()) >= targetRPM
    }

    fun shootCMD(): Command = InstantCommand({ shoot() }, this)
    fun shootCMD(): Command = InstantCommand({shoot()}, this)

    fun stopShootCMD(): Command = InstantCommand({stopShoot()}, this)
}