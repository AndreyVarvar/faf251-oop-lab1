package org.example.formatter;

import java.util.List;
import java.util.Map;
import java.util.Random;

import org.example.misc.Logger;
import org.example.misc.TextColor;

public class PatternFormatter extends AbstractFormatter {
  private String template;

  private static Map<Logger.Level, List<String>> funnyMessages = Map.ofEntries(
      Map.entry(Logger.Level.TRACE,
          List.of("Here is your useless trace", "I'm useless", "I bet you won't even see me")),
      Map.entry(Logger.Level.INFO,
          List.of("Top 10 interesting facts. No 1: ", "Want to hear something interesting?", "Hey")),
      Map.entry(Logger.Level.WARN,
          List.of("Woah there buddy", "I'll let you go off with a warning this time", "I'm not mad, I'm dissapointed")),
      Map.entry(Logger.Level.ERROR,
          List.of("Let me talk to the developer directly", "Sell me this error", "Uh oh, someone fumbled big time!")));

  private static Random RANDOM = new Random();

  public PatternFormatter() {
    this.template = "[%t] [%l] %n: %m";
  }

  public PatternFormatter(String template) {
    this.template = template;
  }

  public String format(Logger.Level logLevel, String loggerName, String message, TextColor color, Object... args) {
    // first, replace reserved special characters
    message = this.template
        .replace("%t", getTimestamp())
        .replace("%l", logLevel.toString())
        .replace("%n", loggerName)
        .replace("%m", message)
        .replace("%r", funnyMessages.get(logLevel).get(RANDOM.nextInt(3))); // forgive me for hardcoded number :P

    // then, replace all other '%'
    message = specialCharFormat(message, args);
    message = color.getColorCode() + message + TextColor.RESET.getColorCode();

    return message;
  }
}
