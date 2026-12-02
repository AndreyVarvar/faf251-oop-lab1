package org.example.formatter;

import org.example.misc.Logger;
import org.example.misc.TextColor;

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
        jsonFormat("message", specialCharFormat(message, args)),
        "}" };

    return String.join(", ", json);
  }
}
