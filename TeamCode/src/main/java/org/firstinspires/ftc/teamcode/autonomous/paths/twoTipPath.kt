package org.firstinspires.ftc.teamcode.autonomous.paths
import com.pedropathing.api.Paths.*
import com.pedropathing.api.Paths
import com.pedropathing.api.PoseFactory
import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import com.qualcomm.hardware.bosch.BNO055IMU
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit
import org.firstinspires.ftc.teamcode.utils.Alliance
import org.firstinspires.ftc.teamcode.utils.autonomous.MirroredPoseFactory


class twoTipPath (alliance: Alliance): MirroredPoseFactory(AngleUnit.DEGREES, alliance) {
        val start = poseFactory.of(66.4621, 1.932, 90.0)
        private val path1 = poseFactory.of(61.8588, 1.6843, 90.0)
        private val point2Start = poseFactory.of(61.8588, 1.6843, 0.0)
        private val point2 = poseFactory.of(6.3034, 46.7918, 0.0)
        private val point3 = poseFactory.of(3.531, 47.001, 0.0)
        private val point4Start = poseFactory.of(3.531, 47.001, 0.0)
        private val point4 = poseFactory.of(57.5677, 131.5872, -90.0)
        private val point5 = poseFactory.of(46.7918, 140.2184, -38.6937)
        private val point6Start = poseFactory.of(46.7918, 140.2184, 0.0)
        private val point6 = poseFactory.of(57.476, 131.5057, -90.0)
        private val point7 = poseFactory.of(7.7158, 116.3125, -163.0211)

        fun path1(): Path = Paths.line(start, path1).linear(start, path1)

        fun path2(): Path = Paths.line(point2Start, point2).linear(point2Start, point2)

        fun path3(): Path = Paths.line(point2, point3).constant(point3)

        fun path4(): Path = Paths.line(point4Start, point4).linear(point4Start, point4)

        fun path5(): Path = Paths.line(point4, point5).reverseTangent()

        fun path6(): Path = Paths.line(point6Start, point6).linear(point6Start, point6)

        fun path7(): Path = Paths.line(point6, point7).tangent()
    }

