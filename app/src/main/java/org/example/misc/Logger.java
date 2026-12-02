package org.example.misc;

import org.example.formatter.Formatter;
import org.example.formatter.PatternFormatter;
import org.example.sink.ConsoleSink;
import org.example.sink.Sink;

public class Logger {
  private String name;
  private static Level level = Level.INFO;
  private Formatter formatter;
  private Sink sink;

  public static enum Level {
    TRACE,
    INFO,
    WARN,
    ERROR;

    public static Level fromString(String type) {
      switch (type) {
        case "TRACE":
          return TRACE;

        case "WARN":
          return WARN;

        case "ERROR":
          return ERROR;

        default:
          return INFO;
      }
    }
  }

  public Logger(String name) {
    this.name = name;
    this.formatter = new PatternFormatter();
    this.sink = new ConsoleSink();
  }

  public Logger(String name, Formatter formatter, Sink sink) {
    this.name = name;
    this.formatter = formatter;
    this.sink = sink;
  }

  public static void setLogLevel(Level newLevel) {
    Logger.level = newLevel;
  }

  public void trace(String message, Object... args) {
    this.log(Logger.Level.TRACE, TextColor.YELLOW, message, args);
  }

  public void info(String message, Object... args) {
    this.log(Logger.Level.INFO, TextColor.BLUE, message, args);
  }

  public void warn(String message, Object... args) {
    this.log(Logger.Level.WARN, TextColor.ORANGE, message, args);
  }

  public void error(String message, Object... args) {
    this.log(Logger.Level.ERROR, TextColor.RED, message, args);
  }

  private void log(Level logLevel, TextColor color, String message, Object... args) {
    if (logLevel.ordinal() < Logger.level.ordinal()) {
      return;
    }

    String formattedString = formatter.format(logLevel, this.name, message, color, args);
    sink.write(formattedString);
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public static Level getLevel() {
    return level;
  }

  public static void setLevel(Level level) {
    Logger.level = level;
  }

  public Formatter getFormatter() {
    return formatter;
  }

  public void setFormatter(Formatter formatter) {
    this.formatter = formatter;
  }

  public Sink getSink() {
    return sink;
  }

  public void setSink(Sink sink) {
    this.sink = sink;
  }
}
