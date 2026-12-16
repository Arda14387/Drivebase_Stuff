// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import java.lang.constant.Constable;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.Spinner;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class SpinnerCommand extends Command {

  private final Spinner spinner;
  private enum spinnerSpeeds{
    SLOW, MEDIUM, FAST
  }

  private spinnerSpeeds spinState;
  private double speed;

  /** Creates a new SpinnerCommand. */
  public SpinnerCommand(Spinner spinner) {
    this.spinner = spinner;

    addRequirements(spinner);
    // Use addRequirements() here to declare subsystem dependencies.
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    switch (spinState) {
      case SLOW:
        speed = Constants.SpinnerConstants.SLOW;
        break;
      case MEDIUM:
        speed = Constants.SpinnerConstants.MEDIUM;
        break;
      case FAST:
        speed = Constants.SpinnerConstants.FAST;
        break;
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
