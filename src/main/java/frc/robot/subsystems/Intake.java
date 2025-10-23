// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {
  //These are the speeds for the intake motors
  public static final int ALGEE_SPEED = 4;
  public static final int CORAL_SPEED = 6;

  /** Creates a new ExampleSubsystem. */
  //These are all the devices involved in controlling the intake
  TalonFX IntakeCoralLeft = new TalonFX(1);
  TalonFX IntakeCoraRight = new TalonFX(2);
  TalonFX IntakeAlgeeLeft = new TalonFX(3);
  TalonFX IntakeAlgeeRight = new TalonFX(4);
  public Intake() {}

  /**
   * Example command factory method.
   *
   * @return a command
   */
  public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
        });
  }
  //Runs the coral motors at a given speed
  public void runCoralMotors(double speed){
    speed = speed/12;
    IntakeCoralLeft.set(speed);
    IntakeCoraRight.set(-speed);
  }
  //Runs the algee motors at a given speed
  public void runAlgeeMotors(double speed){
    speed = speed/12;
    IntakeAlgeeLeft.set(speed);
    IntakeAlgeeRight.set(-speed);
  }

  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
