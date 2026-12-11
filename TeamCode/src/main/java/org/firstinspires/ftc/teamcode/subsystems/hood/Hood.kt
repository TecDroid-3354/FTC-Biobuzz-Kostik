package org.firstinspires.ftc.teamcode.subsystems.hood

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import org.firstinspires.ftc.teamcode.utils.devices.OpServoEx
import org.firstinspires.ftc.teamcode.utils.units.Angle

/** Servo-controlled shooter hood. */
class Hood : SubsystemBase() {
    private lateinit var servo: OpServoEx
    private var targetAngle = HoodConstants.Positions.initial


    // Aca inizializo el hood
    fun initialize(hardwareMap: HardwareMap) {
        servo = OpServoEx(hardwareMap, HoodConstants.Identification.servoId)
        servo.applyConfiguration(HoodConstants.Configuration.servoConfig)
        servo.setServoPosition(
            targetAngle,
            HoodConstants.Configuration.limits,
            HoodConstants.Configuration.gearRatio
        )
    }

    // Hola jp o sam o mi tocayo esta funcion solo ajusta el angulo del hood :}
    fun setAngle(angle: Angle) {
        targetAngle = Angle.fromDegrees(
            angle.degrees.coerceIn(
                HoodConstants.Configuration.limits.start.degrees,
                HoodConstants.Configuration.limits.endInclusive.degrees
            )
        )
        servo.setServoPosition(
            targetAngle,
            HoodConstants.Configuration.limits,
            HoodConstants.Configuration.gearRatio
        )
    }

    fun getTargetAngle(): Angle = targetAngle

    fun setAngleCMD(angle: Angle): Command = InstantCommand({ setAngle(angle) }, this)

    fun initialPositionCMD(): Command = setAngleCMD(HoodConstants.Positions.initial)

    fun shootingPositionCMD(): Command = setAngleCMD(HoodConstants.Positions.shooting) // para aprovechar Set angle jijiijjiiji
}
