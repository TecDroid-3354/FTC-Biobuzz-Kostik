package org.firstinspires.ftc.teamcode.subsystems.shooter

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import org.firstinspires.ftc.teamcode.utils.devices.OpMotorEx
import org.firstinspires.ftc.teamcode.utils.units.AngularVelocity

class Shooter(hardwareMap: HardwareMap): SubsystemBase() {

    private val leftMotor = OpMotorEx(hardwareMap, ShooterConstants.Identification.leftMotorID)
    private val rightMotor = OpMotorEx(hardwareMap, ShooterConstants.Identification.rightMotorID)
    private var targetVelocity = AngularVelocity.fromRpm(0.0)

    init {
        leftMotor.applyConfigurationAndResetEncoder(
            ShooterConstants.Configuration.leftConfiguration)
        rightMotor.applyConfigurationAndResetEncoder(
            ShooterConstants.Configuration.rightConfiguration)
    }

    override fun periodic() {
        if (targetVelocity.rpm == 0.0) {leftMotor.stopMotor(); rightMotor.stopMotor()}
        else {leftMotor.setVelocity(targetVelocity); rightMotor.setVelocity(targetVelocity)}
    }

    private fun shoot() {
        targetVelocity = AngularVelocity.fromRpm(ShooterConstants.Tuneables.targetRPM)
    }

    private fun stopShoot(){
        targetVelocity = AngularVelocity.fromRpm(0.0)
    }

    fun shootCMD() : Command {
        return InstantCommand({shoot()})
    }

    fun stopShootCMD() : Command {
        return InstantCommand({stopShoot()})
    }

    fun getLeftMeasuredRPM(): Double = leftMotor.getVelocity().get().rpm
    fun getRightMeasuredRPM(): Double = rightMotor.getVelocity().get().rpm
    fun targetvelocity(): Double = targetVelocity.rpm
}

