package org.firstinspires.ftc.teamcode.systems.commands

import com.qualcomm.robotcore.util.ElapsedTime
import com.seattlesolvers.solverslib.command.CommandBase
import com.seattlesolvers.solverslib.command.SubsystemBase
import org.firstinspires.ftc.teamcode.utils.units.Time
import java.util.function.BooleanSupplier

class IntakedexOnCurrentDetection(
    private val pulseTime: Time,
    private val enableIndex: Runnable,
    private val stopIndex: Runnable,
    private val indexCurrentAbove4Pollen: BooleanSupplier,
    private val enableIntake: Runnable,
    private val stopIntake: Runnable,
    private val rollersCurrentPollenIntake: BooleanSupplier,
    vararg requirements: SubsystemBase
): CommandBase() {

    private enum class IndexState { WAITING_FOR_BALL, INDEXING, FULL }

    private var indexState = IndexState.WAITING_FOR_BALL

    private val timer = ElapsedTime()

    init {
        addRequirements(*requirements)
    }

    override fun initialize() {
        indexState = IndexState.WAITING_FOR_BALL
        enableIntake.run()
        timer.reset()
    }

    override fun execute() {
        when (indexState) {
            IndexState.WAITING_FOR_BALL -> if (rollersCurrentPollenIntake.asBoolean) {
                enableIndex.run()
                timer.reset()

                indexState = IndexState.INDEXING
            }
            IndexState.INDEXING ->
                if (indexCurrentAbove4Pollen.asBoolean) {
                    indexState = IndexState.FULL
                } else if (timer.milliseconds() >= pulseTime.millis) {
                    stopIndex.run()
                    indexState = IndexState.WAITING_FOR_BALL
                }
            IndexState.FULL -> {
                stopIndex.run()
                stopIntake.run()
            }
        }
    }

    override fun end(interrupted: Boolean) {
        stopIndex.run()
        stopIntake.run()
    }

    override fun isFinished(): Boolean = false
}