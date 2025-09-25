// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DriveTrain extends SubsystemBase {
  SparkMax left1 = new SparkMax(4, MotorType.kBrushless);
  SparkMax left2 = new SparkMax(3, MotorType.kBrushless);
  SparkMax right1 = new SparkMax(1, MotorType.kBrushless);
  SparkMax right2 = new SparkMax(2, MotorType.kBrushless);

  public void tankDrive(double left, double right) {
    left1.set(left);
    left2.set(left);
    right1.set(-right);
    right2.set(-right);
  }
}
