package org.firstinspires.ftc.teamcode.systems

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.subsystems.arm.Arm
import org.firstinspires.ftc.teamcode.subsystems.hood.Hood
import org.firstinspires.ftc.teamcode.subsystems.indexer.Indexer
import org.firstinspires.ftc.teamcode.subsystems.intake.Intake
import org.firstinspires.ftc.teamcode.subsystems.lid.Lid
import org.firstinspires.ftc.teamcode.subsystems.mecanum.Mecanum
import org.firstinspires.ftc.teamcode.subsystems.shooter.Shooter
import org.firstinspires.ftc.teamcode.subsystems.turret.Turret

class Superstructure(
    val hardwareMap: HardwareMap,
    val telemetry: Telemetry):
    SubsystemBase() {

    lateinit var arm : Arm
    lateinit var hood: Hood
    lateinit var indexer: Indexer
    lateinit var intake: Intake
    lateinit var lid: Lid
    lateinit var mecanum: Mecanum
    lateinit var shooter: Shooter
    lateinit var turret: Turret

    init {
        subsystemInitialization()
    }

    fun subsystemInitialization(){
        arm = Arm(hardwareMap)
        hood = Hood()
        intake = Intake(hardwareMap)
        shooter = Shooter(hardwareMap)
    }

    fun toggleArmCMD() : Command{
        return InstantCommand({arm.toggleArm()})
    }

    fun shootCMD(): Command{
        return InstantCommand({shooter.shoot()})
    }

}