package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX; // Import TalonFX
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Wrist extends SubsystemBase {
  private final TalonFX WristMotor; // Declare the motor controller
  private final PIDController pid = new PIDController(1, 0, 0);

  public Wrist() {
    // Initialize the motor controller with the appropriate CAN ID
    WristMotor = new TalonFX(1); // Replace 1 with the actual CAN ID of the motor
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    //This keeps track of the wrist position on the dashboard
    SmartDashboard.putNumber("Wrist Position", WristMotor.getPosition().getValueAsDouble());
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }

  public void setPos(double position) {
    // Set the motor output based on the PID controller's calculation
    WristMotor.set(Math.min(pid.calculate(WristMotor.getPosition().getValueAsDouble(), position) / 12, 8));
  }

  public double getCurrentPosition() {
    return WristMotor.getPosition().getValueAsDouble();
  }
}
