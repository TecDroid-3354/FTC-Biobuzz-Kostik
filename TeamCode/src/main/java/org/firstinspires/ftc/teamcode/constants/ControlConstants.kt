package org.firstinspires.ftc.teamcode.constants

import com.qualcomm.robotcore.hardware.PIDCoefficients
import org.firstinspires.ftc.teamcode.utils.units.Angle

object SubsystemControlGains{
    //
    // MECANUM
    //
    val MECANUM_ANGLE_PID = PIDCoefficients(1.0, 0.0, 0.0)
}

object DriveMultipliers{
    val FORWARD_VELOCITY_MULTIPLIER = 1.0
    val LATERAL_VELOCITY_MULTIPLIER = 1.0
    val TURN_VELOCITY_MULTIPLIER = 1.0
}

object SubsystemTolerances{
    val TURRET_ANGLE_TOLERANCE = Angle.fromDegrees(1.5)
}

object SubsystemLimits{
    val TURRET_ANGLE_LIMITS = Angle.fromDegrees(-159.0)..Angle.fromDegrees(157.0)
}

object SubsystemPresetTargets{
    val TURRET_HOME_ANGLE = Angle.fromDegrees(180.0)
}