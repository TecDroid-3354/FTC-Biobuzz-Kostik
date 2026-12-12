package org.firstinspires.ftc.teamcode.subsystems.indexer

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import org.firstinspires.ftc.teamcode.utils.devices.OpMotorEx

class Indexer(private val hardwareMap: HardwareMap) : SubsystemBase() {
    private lateinit var indexerMotor: OpMotorEx

    init {
        configureMotor()
    }

    fun enableIndexer(){
        indexerMotor.setPower(0.7)
    }
    fun disableIndexer(){
        indexerMotor.setPower(0.0)
    }
    fun inverseIndexer(){
        indexerMotor.setPower(-0.7)
    }

    fun getMeasuredRPM(): Double = indexerMotor.getVelocity().get().rpm

    fun enableIndexerCMD() : InstantCommand {
        return InstantCommand({enableIndexer()}, this)
    }
    fun inverseIndexerCMD() : InstantCommand {
        return InstantCommand({inverseIndexer()}, this)
    }
    fun disableIndexerCMD() : InstantCommand {
        return InstantCommand({disableIndexer()}, this)
    }

    private fun configureMotor(){
        indexerMotor = OpMotorEx(hardwareMap, IndexerConstants.Identification.INDEXER_MOTOR_ID)
        indexerMotor.applyConfigurationAndResetEncoder(IndexerConstants.Configuration.config)
    }
}