package org.example.formatter;

import org.example.misc.Logger;
import org.example.misc.TextColor;

public interface Formatter {
  String format(Logger.Level logLevel, String loggerName, String message, TextColor color, Object... args);
}
