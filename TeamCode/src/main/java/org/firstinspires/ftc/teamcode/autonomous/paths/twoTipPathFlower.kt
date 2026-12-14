package org.firstinspires.ftc.teamcode.autonomous.paths
import com.pedropathing.api.Paths.*
import com.pedropathing.api.Paths
import com.pedropathing.api.PoseFactory
import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit
import org.firstinspires.ftc.teamcode.utils.Alliance
import org.firstinspires.ftc.teamcode.utils.autonomous.MirroredPoseFactory

class twoTipPathFlower (alliance: Alliance): MirroredPoseFactory(AngleUnit.DEGREES, alliance) {

        val start = poseFactory.of(1.4647, 58.0089, 90.0)
        private val path1 = poseFactory.of(57.0462, 2.312, 90.0)
        private val point2 = poseFactory.of(5.7803, 47.001, -41.079)
        private val point3 = poseFactory.of(0.9154, 46.7395, 3.0774)
        private val point4Start = poseFactory.of(0.9154, 46.7395, 0.0)
        private val point4 = poseFactory.of(58.3524, 138.806, -90.0)
        private val point5 = poseFactory.of(46.6872, 139.6953, -4.3594)
        private val point6Start = poseFactory.of(46.6872, 139.6953, 0.0)
        private val point6 = poseFactory.of(58.457, 138.6491, -90.0)
        private val point7 = poseFactory.of(7.7158, 116.0509, -155.9937)

        fun path1(): Path = Paths.line(start, path1).linear(start, path1)

        fun path2(): Path = Paths.line(path1, point2).reverseTangent()

        fun path3(): Path = Paths.line(point2, point3).reverseTangent()

        fun path4(): Path = Paths.line(point4Start, point4).linear(point4Start, point4)

        fun path5(): Path = Paths.line(point4, point5).reverseTangent()

        fun path6(): Path = Paths.line(point6Start, point6).linear(point6Start, point6)

        fun path7(): Path = Paths.line(point6, point7).tangent()
    }

