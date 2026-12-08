package org.firstinspires.ftc.teamcode.subsystems.intake

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.Subsystem
import org.firstinspires.ftc.teamcode.utils.devices.OpMotorEx

class Intake (private val hardwareMap: HardwareMap) : Subsystem {
    private lateinit var intakeMotor : OpMotorEx

    init {
        configureMotor()
    }

    private fun turnOnIntake() {
        intakeMotor.setPower(0.7)
    }

    private fun turnOffIntake() {
        intakeMotor.setPower(0.0)
    }

    private fun outtake() {
        intakeMotor.setPower(-0.7)
    }

    fun turnOnIntakeCMD() : Command {
        return InstantCommand({turnOnIntake()})
    }
    fun turnOffIntakeCMD() : Command {
        return InstantCommand({turnOffIntake()})
    }
    fun outtakeCMD() : Command {
        return InstantCommand({outtake()})
    }

    private fun configureMotor() {
        intakeMotor = OpMotorEx(hardwareMap, IntakeConstants.Identification.INTAKE_MOTOR_ID)
        intakeMotor.applyConfigurationAndResetEncoder(IntakeConstants.Configuration.config)
    }
}