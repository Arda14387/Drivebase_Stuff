// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.Spinner;

public class RobotContainer {

  private final CommandXboxController xboxController;


  public RobotContainer() {
    xboxController = new CommandXboxController(0);

    private final Spinner spinner();

    configureBindings();
    

    configureBindings();
  }

  private void configureBindings() {
    xboxController.a().whileTrue(new SpinnerCommand());
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
