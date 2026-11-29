import java.text.SimpleDateFormat;
import java.util.Calendar;

interface Formatter {
  public enum Color {
    RESET("\u001B[0m"),
    RED("\u001B[31m"),
    GREEN("\u001B[32m"),
    YELLOW("\u001B[33m"),
    ORANGE("\033[38;5;208m"),
    BLUE("\u001B[34m");

    private final String colorCode;

    Color(String colorCode) {
      this.colorCode = colorCode;
    }

    public String getColorCode() {
      return this.colorCode;
    }
  }

  static Integer indexOf(String message, char toFindIndexOf) {
    char previous = ' '; // if previous == '\', then we ignore the next character
    Integer index = -1;

    for (int i = 0; i < message.length(); i++) {
      if (previous == '\\') {
        previous = ' ';
        continue;
      }

      char c = message.charAt(i);

      previous = c;

      if (c == toFindIndexOf) {
        index = i;
        break;
      }
    }

    return index;
  }

  static String specialCharFormat(String message, Object... args) {
    for (Object arg : args) {
      Integer index = Formatter.indexOf(message, '%');
      if (index == -1) {
        break;
      }

      message = message.substring(0, index) + arg.toString() + message.substring(index + 1);
    }

    return message;
  }

  static String getTimestamp() {
    Calendar cal = Calendar.getInstance();

    SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss.SS");

    String formattedTime = sdf.format(cal.getTime());

    return formattedTime;
  }

  String format(Logger.Level logLevel, String loggerName, String message, Color color, Object... args);
}
