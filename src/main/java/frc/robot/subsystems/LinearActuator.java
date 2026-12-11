// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.RollerConstants;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.wpilibj2.command.Command;

/** Class to run the rollers over CAN */
public class LinearActuator extends SubsystemBase {
  private final SparkMax rollerMotorTop;
//   private final SparkFlex rollerMotorBottom;

  public LinearActuator() {
    // Set up the roller motor as a brushed motor
    rollerMotorTop = new SparkMax(RollerConstants.TOP_ROLLER_MOTOR_ID, MotorType.kBrushless);
    //rollerMotorBottom = new SparkFlex(RollerConstants.BOTTOM_ROLLER_MOTOR_ID, MotorType.kBrushless);

    // Set can timeout. Because this project only sets parameters once on
    // construction, the timeout can be long without blocking robot operation. Code
    // which sets or gets parameters during operation may need a shorter timeout.
    rollerMotorTop.setCANTimeout(250);
    //rollerMotorBottom.setCANTimeout(250);

    // Create and apply configuration for roller motor. Voltage compensation helps
    // the roller behave the same as the battery
    // voltage dips. The current limit helps prevent breaker trips or burning out
    // the motor in the event the roller stalls.
    SparkFlexConfig rollerConfig = new SparkFlexConfig();
    rollerConfig.voltageCompensation(RollerConstants.ROLLER_MOTOR_VOLTAGE_COMP);
    rollerConfig.smartCurrentLimit(RollerConstants.ROLLER_MOTOR_CURRENT_LIMIT);

    // rollerConfig.softLimit
    // .forwardSoftLimit(100)
    // .forwardSoftLimitEnabled(true)
    // .reverseSoftLimit(0)
    // .reverseSoftLimitEnabled(true);

   // rollerMotorBottom.configure(rollerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    rollerMotorTop.configure(rollerConfig.inverted(false), ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

  }

  @Override
  public void periodic() {
  }

  /** This is a method that makes the roller spin */
  public void setActuatorSpeed(double Speed) {
    rollerMotorTop.set(Speed);
    //rollerMotorBottom.set(bottomForward - bottomReverse);
  }

  public Command ActuatorOut(double speed){
    return runEnd(()-> {
        setActuatorSpeed(-speed);
    }, () -> {
      setActuatorSpeed(0);
    });
  }

  public Command ActuatorIn(double speed){
    return runEnd(()-> {
        setActuatorSpeed(speed);
    }, () -> {
      setActuatorSpeed(0);
    }
    );
  }

}