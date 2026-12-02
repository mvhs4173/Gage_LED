// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import static edu.wpi.first.units.Units.Percent;
import static edu.wpi.first.units.Units.Seconds;

import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj.LEDPattern;
import edu.wpi.first.wpilibj.LEDPattern.GradientType;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import java.util.Map;

public class Leds extends SubsystemBase {

  private AddressableLED m_AddressableLED;
  private AddressableLEDBuffer m_AddressableLEDBuffer;
  private int m_length;
  private int m_pwmPort;
  private int m_damageLevel;

  /** Creates a new Leds. */
  public Leds() {
    m_pwmPort = 6;
    m_length = 40;
    m_AddressableLED = new AddressableLED(m_pwmPort);
    m_AddressableLEDBuffer = new AddressableLEDBuffer(m_length);
    m_AddressableLED.setLength(m_length);
    setDamageLevel(0);
    m_AddressableLED.start();
  }

  @Override
  public void periodic() {
    applyToBuffers();
    m_AddressableLED.setData(m_AddressableLEDBuffer);
    // This method will be called once per scheduler run
  }

  public void setDamageLevel(int level) {
    m_damageLevel = level;
  }

  private void applyToBuffers() {
    if (m_damageLevel == 0) {
      LEDPattern green = LEDPattern.solid(Color.kRed).atBrightness(
        Percent.of(50)
      );
      green.applyTo(m_AddressableLEDBuffer);
      //m_AddressableLED.setData(m_AddressableLEDBuffer);
    }

    if (m_damageLevel == 1) {
      LEDPattern pattern = LEDPattern.solid(Color.kRed).atBrightness(
        Percent.of(50)
      );
      //pattern = pattern.blink(Seconds.of(0.5), Seconds.of(0.9));
      pattern.applyTo(m_AddressableLEDBuffer);
      //m_AddressableLED.setData(m_AddressableLEDBuffer);
    }

    if (m_damageLevel == 2) {
      LEDPattern steps = LEDPattern.steps(
        Map.of(0, Color.kRed, 0.5, Color.kGreen, 1, Color.kWhite)
      )
        .blink(Seconds.of(1.0), Seconds.of(0.5))
        .atBrightness(Percent.of(50));
      steps.applyTo(m_AddressableLEDBuffer);
      m_AddressableLED.setData(m_AddressableLEDBuffer);
      //m_AddressableLED.setData(m_AddressableLEDBuffer);
    }
  }
}
