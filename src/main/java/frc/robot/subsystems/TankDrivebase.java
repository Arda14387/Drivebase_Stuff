// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class TankDrivebase extends SubsystemBase {
  private final SparkMax leftMaster, leftSlave, rightMaster, rightSlave;
  private final DifferentialDrive drive;
  /** Creates a new TankDrivebase. */
  public TankDrivebase() {
    leftMaster = new SparkMax(0, MotorType.kBrushed);
    leftMaster.configure(
      new SparkMaxConfig().idleMode(IdleMode.kBrake), ResetMode.kNoResetSafeParameters,
       PersistMode.kPersistParameters);
    
    rightMaster = new SparkMax(1, MotorType.kBrushed);
    rightMaster.configure(
      new SparkMaxConfig().idleMode(IdleMode.kBrake), ResetMode.kNoResetSafeParameters,
       PersistMode.kPersistParameters);

    leftSlave = new SparkMax(0, MotorType.kBrushed);
    leftSlave.configure(
      new SparkMaxConfig().follow(leftMaster), ResetMode.kNoResetSafeParameters,
       PersistMode.kPersistParameters);

    rightSlave = new SparkMax(0, MotorType.kBrushed);
    rightSlave.configure(
      new SparkMaxConfig().follow(rightMaster), ResetMode.kNoResetSafeParameters,
       PersistMode.kPersistParameters);
       drive = new DifferentialDrive(leftMaster::set, rightMaster::set);
  }

  public void setLeftSpeed(double speed){
    rightMaster.set(speed);
  }

  public void setRightSpeed(double speed){
    rightMaster.set(speed);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
