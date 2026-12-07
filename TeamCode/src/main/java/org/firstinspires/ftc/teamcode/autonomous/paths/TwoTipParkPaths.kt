package org.firstinspires.ftc.teamcode.autonomous.paths

import com.pedropathing.api.Paths.*
import com.pedropathing.paths.Path
import com.pedropathing.paths.interpolator.Interpolator
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit
import org.firstinspires.ftc.teamcode.utils.Alliance
import org.firstinspires.ftc.teamcode.utils.autonomous.MirroredPoseFactory

class TwoTipParkPaths(alliance: Alliance): MirroredPoseFactory(AngleUnit.DEGREES, alliance) {

    val start = poseFactory.of(58.0, 9.0, 180.0)
    private val point1 = poseFactory.of(46.3608, 13.0, 180.0)
    private val point2Start = poseFactory.of(46.3608, 13.0, 180.0)
    private val point2 = poseFactory.of(15.0, 9.1019, 180.0)
    private val point2Control1 = poseFactory.of(37.941, 8.2048, 0.0)
    private val point3 = poseFactory.of(27.6239, 9.0, 179.5377)
    private val point4 = poseFactory.of(15.0, 10.5, 180.0)
    private val point4Control1 = poseFactory.of(21.6981, 11.6807, 0.0)
    private val point4Segment1Start = poseFactory.of(15.0, 10.5, 180.0)
    private val point4Segment1End = poseFactory.of(15.0, 10.5, 200.0)
    private val point4Segment2Start = poseFactory.of(15.0, 10.5, 200.0)
    private val point4Segment2End = poseFactory.of(15.0, 10.5, 180.0)
    private val point5 = poseFactory.of(58.5, 124.3584, 90.0)
    private val point5Control1 = poseFactory.of(41.7242, 125.116, 0.0)
    private val point5Segment1Start = poseFactory.of(58.5, 124.3584, 180.0)
    private val point5Segment1End = poseFactory.of(58.5, 124.3584, 80.0)
    private val point5Segment2Start = poseFactory.of(58.5, 124.3584, 80.0)
    private val point5Segment2End = poseFactory.of(58.5, 124.3584, 90.0)
    private val point6 = poseFactory.of(51.0, 113.0, 90.0)
    private val point7 = poseFactory.of(51.0, 126.29, 90.0)
    private val point8 = poseFactory.of(51.0, 118.0, 90.0)
    private val point9 = poseFactory.of(51.0, 127.29, 90.0)
    private val point10Start = poseFactory.of(51.0, 127.29, 90.0)
    private val point10 = poseFactory.of(16.4367, 96.1983, 0.0)
    private val point10Control1 = poseFactory.of(41.5856, 96.1983, 0.0)

    fun path1(): Path = line(start, point1).linear(start, point1)

    fun path2(): Path = curve(point2Start, point2Control1, point2).linear(point2Start, point2)

    fun path3(): Path = line(point2, point3).reverseTangent()

    fun path4(): Path = curve(point3, point4Control1, point4).heading(Interpolator.piecewise().until(0.3, Interpolator.linear(point4Segment1Start, point4Segment1End)).until(1.0, Interpolator.linear(point4Segment2Start, point4Segment2End)))

    fun path5(): Path = curve(point4, point5Control1, point5).heading(Interpolator.piecewise().until(0.3, Interpolator.linear(point5Segment1Start, point5Segment1End)).until(1.0, Interpolator.linear(point5Segment2Start, point5Segment2End)))

    fun path6(): Path = line(point5, point6).constant(point6)

    fun path7(): Path = line(point6, point7).constant(point7)

    fun path8(): Path = line(point7, point8).reverseTangent()

    fun path9(): Path = line(point8, point9).constant(point9)

    fun path10(): Path = curve(point10Start, point10Control1, point10).linear(point10Start, point10)
}
