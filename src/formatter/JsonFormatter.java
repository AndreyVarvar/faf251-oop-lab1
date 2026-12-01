package src.formatter;

import src.misc.Logger;
import src.misc.TextColor;

public class JsonFormatter extends AbstractFormatter {
  private String jsonFormat(String key, String val) {
    return "\"" + key + "\": \"" + val + "\"";
  }

  @Override
  public String format(Logger.Level logLevel, String loggerName, String message, TextColor color,
      Object... args) {

    String[] json = {
        "{",
        jsonFormat("time", getTimestamp()),
        jsonFormat("level", logLevel.toString()),
        jsonFormat("logger", loggerName),
        jsonFormat("message", message),
        "}" };

    return String.join(", ", json);
  }
}
