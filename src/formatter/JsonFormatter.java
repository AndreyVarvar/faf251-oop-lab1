package src.formatter;

import src.misc.Logger;

public class JsonFormatter implements Formatter {
  private String jsonFormat(String key, String val) {
    return "\"" + key + "\": \"" + val + "\"";
  }

  @Override
  public String format(Logger.Level logLevel, String loggerName, String message, Formatter.Color color,
      Object... args) {

    String[] json = {
        "{",
        jsonFormat("time", Formatter.getTimestamp()),
        jsonFormat("level", logLevel.toString()),
        jsonFormat("logger", loggerName),
        jsonFormat("message", message),
        "}" };

    return String.join(", ", json);
  }
}
