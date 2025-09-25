// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import frc.robot.subsystems.DriveTrain;
import frc.robot.subsystems.Shooter;

public class Robot extends TimedRobot {
  DriveTrain driveTrain = new DriveTrain();
  Shooter shooter = new Shooter();
  XboxController controller = new XboxController(0);

  @Override
  public void robotPeriodic() {
    // Line below can never be deleted!!
    CommandScheduler.getInstance().run();
  }

  @Override
  public void teleopPeriodic() {
    // No need to rely upon commands for basic driving
    driveTrain.tankDrive(-controller.getLeftY(), -controller.getRightY());

    // A shoot, B reverse, else stop
    if (controller.getAButton()) {
      shooter.shoot();
    } else if (controller.getBButton()) {
      shooter.reverse();
    } else {
      shooter.stop();
    }
  }
}
