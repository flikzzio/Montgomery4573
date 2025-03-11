package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Elevator extends SubsystemBase {
    private final SparkMax elevatorMotor1;
    private final SparkMax elevatorMotor2;
    private final RelativeEncoder elevatorEncoder;
    


    public Elevator() {
    elevatorMotor1 = new SparkMax(5, MotorType.kBrushless);
    elevatorEncoder = elevatorMotor1.getEncoder();
    elevatorMotor2 = new SparkMax(6, MotorType.kBrushless);

    }       

    public double getElevatorHeight() {
        return -elevatorEncoder.getPosition();
    }

    public void moveElevator(double speed) {
        elevatorMotor1.set(speed);
        elevatorMotor2.set(speed);
        System.out.println("Elevator height: " + getElevatorHeight());
    }
    public void stopElevator() {
        elevatorMotor1.set(0);
        elevatorMotor2.set(0);
    }
    public void moveElevatorUp() {
        moveElevator(-0.5);
    }
    public void moveElevatorDown() {
        moveElevator(0.3);
    }
}
    

