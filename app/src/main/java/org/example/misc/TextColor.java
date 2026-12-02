package org.example.misc;

public enum TextColor {
  RESET("\u001B[0m"),
  RED("\u001B[31m"),
  GREEN("\u001B[32m"),
  YELLOW("\u001B[33m"),
  ORANGE("\033[38;5;208m"),
  BLUE("\u001B[34m");

  private final String colorCode;

  TextColor(String colorCode) {
    this.colorCode = colorCode;
  }

  public String getColorCode() {
    return this.colorCode;
  }
}
