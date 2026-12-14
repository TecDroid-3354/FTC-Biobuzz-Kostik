package org.firstinspires.ftc.teamcode.systems

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.ParallelCommandGroup
import com.seattlesolvers.solverslib.command.SequentialCommandGroup
import com.seattlesolvers.solverslib.command.SubsystemBase
import com.seattlesolvers.solverslib.command.WaitUntilCommand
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
    val telemetry: Telemetry
) : SubsystemBase() {
    lateinit var arm: Arm
    lateinit var hood: Hood
    lateinit var indexer: Indexer
    lateinit var intake: Intake
    lateinit var lid: Lid
    lateinit var shooter: Shooter
    lateinit var turret: Turret

    init {
        subsystemInitialization()
    }

    fun subsystemInitialization() {
        arm = Arm(hardwareMap)
        hood = Hood(hardwareMap)
        indexer = Indexer(hardwareMap)
        intake = Intake(hardwareMap)
        lid = Lid(hardwareMap)
        shooter = Shooter(hardwareMap)
        turret = Turret(hardwareMap)
    }

    fun toggleArmCMD(): Command =
        arm.toggleCMD()

    fun closeArmCMD(): Command =
        arm.closeCMD()

    fun toggleLidCMD(): Command =
        lid.toggleCMD()

    fun closeLidCMD(): Command =
        lid.closeCMD()

    fun shootCMD(): Command = ParallelCommandGroup(
        hood.shootingPositionCMD(),
        shooter.shootCMD()
    )

    fun spinUpThenIntakeCMD(): Command = SequentialCommandGroup(
        shootCMD(),
        WaitUntilCommand { shooter.hasReachedTargetRPM() },
        closeLidCMD(),
        intakeCMD()
    )

    fun stopShooterCMD(): Command = ParallelCommandGroup(
    fun stopShootCMD(): Command = ParallelCommandGroup(
        shooter.stopShootCMD(),
        hood.initialPositionCMD()
    )

    fun stopShootSequenceCMD(): Command = ParallelCommandGroup(
        stopShooterCMD(),
        stopIntakeCMD()
    )

    fun intakeCMD(): Command = ParallelCommandGroup(
        intake.turnOnIntakeCMD(),
        indexer.enableIndexerCMD()
    )

    fun intakeWithActiveLidCMD(): Command = ParallelCommandGroup(
        intakeCMD(),
        lid.openPositionCMD()
    )

    fun stopIntakeCMD(): Command = ParallelCommandGroup(
        intake.turnOffIntakeCMD(),
        indexer.disableIndexerCMD()
    )

    fun outtakeCMD(): Command = ParallelCommandGroup(
        lid.closeCMD(),
        intake.outtakeCMD(),
        indexer.inverseIndexerCMD()
    )

    fun turretHomeCMD(): Command =
        turret.setTurretZeroAngleCMD()

    fun manualTurretCMD(joystickX: () -> Double): Command =
        turret.manualControlCMD(joystickX)
}