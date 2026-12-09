package org.firstinspires.ftc.teamcode.subsystems.arm

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.hardware.servos.ServoEx

class Arm(hardwareMap: HardwareMap) {

    private val leftServo = ServoEx(
        hardwareMap,
        ArmConstants.Identification.armLeftId,
        ArmConstants.Configuration.servoMinDegrees,
        ArmConstants.Configuration.servoMaxDegrees
    )
    private val rightServo = ServoEx(
        hardwareMap,
        ArmConstants.Identification.armRightId,
        ArmConstants.Configuration.servoMinDegrees,
        ArmConstants.Configuration.servoMaxDegrees
    )

    private var isActive = false

    init {
        leftServo.setInverted(ArmConstants.Configuration.inverted)
        rightServo.setInverted(ArmConstants.Configuration.inverted)
        moveToInitialPosition()
    }

    private fun activate() {
        val angle = ArmConstants.Positions.active.degrees
        leftServo.set(angle)
        rightServo.set(angle)
        isActive = true
    }

    private fun moveToInitialPosition() {
        val angle = ArmConstants.Positions.initial.degrees
        leftServo.set(angle)
        rightServo.set(angle)
        isActive = false
    }

    fun currentArmAngle(): Double {
        return if (isActive) {
            ArmConstants.Positions.active.degrees
        } else {
            ArmConstants.Positions.initial.degrees
        }
    }

    fun toggleCMD(): Command {
        return InstantCommand({
            if (isActive) moveToInitialPosition() else activate()
        })
    }
    fun closeCMD(): Command {
        return InstantCommand({ moveToInitialPosition() })
    }
}