// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {

  SparkMax shooterMotor = new SparkMax(5, com.revrobotics.spark.SparkLowLevel.MotorType.kBrushless);

  public void shoot() {
    shooterMotor.set(1);
  }

  public void stop() {
    shooterMotor.set(0);
  }

  public void reverse() {
    shooterMotor.set(-1);
  }
}
