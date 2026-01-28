// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.subsystems.Drivetrain;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
//import edu.wpi.first.wpilibj.xrp.XRPRangefinder;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.AnalogInput;

public class USSensor extends SubsystemBase {
  AnalogInput us_sensor = new AnalogInput(2);

  //Drivetrain drivetrain = new Drivetrain();

  public USSensor() {
    // Device number 4 maps to the physical Servo 1 port on the XRP
  }

  public Command DoNothing()
  {
    return runEnd(
      () -> {},
      () -> {}
    );
  }

  public double sensorValue()
  {
    return us_sensor.getValue();
  }

  public void Repel(double sensor, double val, Drivetrain dt)
  {
    double dist = (val / 800) + 20;

    if (sensor <= dist) 
    {    
      dt.arcadeDrive(-1, 0);
    }
  }
  // Use mm
  public Command RepelFromDistance(double dist) {

    double distance = (dist / 800) + 20;

    return run(
      () -> {
        if (us_sensor.getValue() == distance)
      {
       //drivetrain.arcadeDrive(-0.5, distance);
      }
      }
      );
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    SmartDashboard.putNumber("Sensor Distance", us_sensor.getValue());
  }

  /**
   * Set the current angle of the arm (0 - 180 degrees).
   *
   * @param angleDeg Desired arm angle in degrees
   */
  
}
