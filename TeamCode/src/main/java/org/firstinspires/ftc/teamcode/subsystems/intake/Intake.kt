package org.firstinspires.ftc.teamcode.subsystems.intake

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import org.firstinspires.ftc.teamcode.utils.devices.OpMotorEx

class Intake (val hardwareMap: HardwareMap) : SubsystemBase() {
    private lateinit var intakeMotor : OpMotorEx
    private fun configureMotor() {
        intakeMotor = OpMotorEx(hardwareMap, IntakeConstants.Identification.INTAKE_MOTOR_ID)
        intakeMotor.applyConfigurationAndResetEncoder(IntakeConstants.Configuration.motorConfiguration)
    }

    init {
        configureMotor()
    }

    fun turnOnIntake() {
        intakeMotor.setPower(0.7)
    }

    fun turnOffIntake() {
        intakeMotor.setPower(0.0)
    }

    fun outtake() {
        intakeMotor.setPower(-0.7)
    }

    fun getMeasuredRPM(): Double = intakeMotor.getVelocity().get().rpm

    fun turnOnIntakeCMD() : Command {
        return InstantCommand({turnOnIntake()}, this)
    }
    fun turnOffIntakeCMD() : Command {
        return InstantCommand({turnOffIntake()}, this)
    }
    fun outtakeCMD() : Command {
        return InstantCommand({outtake()}, this)
    }
}