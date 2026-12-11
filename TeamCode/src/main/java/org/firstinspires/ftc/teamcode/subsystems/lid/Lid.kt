package org.firstinspires.ftc.teamcode.subsystems.lid

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import com.seattlesolvers.solverslib.hardware.servos.ServoEx

class Lid(hardwareMap: HardwareMap) : SubsystemBase() {
    private val servo = ServoEx(
        hardwareMap,
        LidConstants.Identification.servoId,
        LidConstants.Configuration.servoMinDegrees,
        LidConstants.Configuration.servoMaxDegrees
    )
    private var isOpen = false

    init {
        servo.setInverted(LidConstants.Configuration.inverted)
        closePosition()
    }

    fun openPosition() {
        servo.set(LidConstants.Positions.open.degrees)
        isOpen = true
    }

    fun closePosition() {
        servo.set(LidConstants.Positions.closed.degrees)
        isOpen = false
    }

    fun togglePosition() {
        if (isOpen) closePosition() else openPosition()
    }

    fun openPositionCMD(): Command = InstantCommand({ openPosition() }, this)

    fun closePositionCMD(): Command = InstantCommand({ closePosition() }, this)

    fun toggleCMD(): Command = InstantCommand({ togglePosition() }, this)

    fun closeCMD(): Command = closePositionCMD()
}
