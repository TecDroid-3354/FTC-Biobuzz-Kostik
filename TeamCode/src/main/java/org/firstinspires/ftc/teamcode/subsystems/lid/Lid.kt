package org.firstinspires.ftc.teamcode.subsystems.lid

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import org.firstinspires.ftc.teamcode.utils.devices.OpServoEx

class Lid(hardwareMap: HardwareMap) : SubsystemBase() {
    private val servo = OpServoEx(hardwareMap, LidConstants.Identification.servoId)
    private var isOpen = false

    init {
        servo.applyConfiguration(LidConstants.Configuration.servoConfig)
        closePosition()
    }

    fun openPosition() {
        servo.runToPosition(LidConstants.Positions.open)
        isOpen = true
    }

    fun closePosition() {
        servo.runToPosition(LidConstants.Positions.closed)
        isOpen = false
    }

    fun openPositionCMD(): Command = InstantCommand({ openPosition() })

    fun closePositionCMD(): Command = InstantCommand({ closePosition() })

    fun toggleCMD(): Command = InstantCommand({
        if (isOpen) closePosition() else openPosition()
    })

    fun closeCMD(): Command = closePositionCMD()
}
