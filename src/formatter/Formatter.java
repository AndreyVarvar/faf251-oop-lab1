package src.formatter;

import src.misc.Logger;
import src.misc.TextColor;

public interface Formatter {
  String format(Logger.Level logLevel, String loggerName, String message, TextColor color, Object... args);
}
