package org.firstinspires.ftc.teamcode.constants

import com.qualcomm.robotcore.hardware.PIDCoefficients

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