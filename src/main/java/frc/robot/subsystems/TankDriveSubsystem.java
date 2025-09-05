// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.WPI_VictorSPX;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.TankDriveConstants;

public class TankDriveSubsystem extends SubsystemBase {

  private static TankDriveSubsystem INSTANCE = null;

  /** Creates a new TankDriveSubsystem. */
  private WPI_VictorSPX leftDriveMaster = new WPI_VictorSPX(TankDriveConstants.LEFTMAIN_ID);
  private WPI_VictorSPX leftDriveSlave = new WPI_VictorSPX(TankDriveConstants.LEFTFOLLOWER_ID);
  private WPI_VictorSPX rightDriveMaster = new WPI_VictorSPX(TankDriveConstants.RIGHTMAIN_ID);
  private WPI_VictorSPX rightDriveSlave = new WPI_VictorSPX(TankDriveConstants.RIGHTFOLLOWER_ID);
  public TankDriveSubsystem() {
    leftDriveSlave.follow(leftDriveMaster);
    rightDriveSlave.follow(rightDriveMaster);
    leftDriveMaster.setInverted(true);
  }

  @Override
  public void periodic() {

  }

  public void tankDrive(double leftInput, double rightInput){
    leftDriveMaster.set(leftInput);
    rightDriveMaster.set(rightInput);
  }

  /**
   * Accesses the static instance of the TankDriveSubsystem singleton
   *
   * @return TankDriveSubsystem Singleton Instance
   */
  public static synchronized TankDriveSubsystem getInstance() {
    if (INSTANCE == null) {
      INSTANCE = new TankDriveSubsystem();
    }
    return INSTANCE;
  }
}
