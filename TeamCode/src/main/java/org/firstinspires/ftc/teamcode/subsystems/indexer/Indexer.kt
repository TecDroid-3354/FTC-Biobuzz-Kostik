package org.firstinspires.ftc.teamcode.subsystems.indexer

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.InstantCommand
import org.firstinspires.ftc.teamcode.utils.devices.OpMotorEx

class Indexer(private val hardwareMap: HardwareMap) {
    private lateinit var indexerMotor: OpMotorEx

    init {
        configureMotor()
    }

    private fun enableIndexer(){
        indexerMotor.setPower(0.7)
    }
    private fun disableIndexer(){
        indexerMotor.setPower(0.0)
    }
    private fun inverseIndexer(){
        indexerMotor.setPower(-0.7)
    }

    fun enableIndexerCMD() : InstantCommand {
        return InstantCommand({enableIndexer()})
    }
    fun inverseIndexerCMD() : InstantCommand {
        return InstantCommand({inverseIndexer()})
    }
    fun disableIndexerCMD() : InstantCommand {
        return InstantCommand({disableIndexer()})
    }

    private fun configureMotor(){
        indexerMotor = OpMotorEx(hardwareMap, IndexerConstants.Identification.INDEXER_MOTOR_ID)
        indexerMotor.applyConfigurationAndResetEncoder(IndexerConstants.Configuration.config)
    }
}