package org.example.misc;

import org.example.formatter.Formatter;
import org.example.formatter.JsonFormatter;
import org.example.formatter.PatternFormatter;
import org.example.misc.Config.ConfigException;
import org.example.sink.AsyncSink;
import org.example.sink.ConsoleSink;
import org.example.sink.FileSink;
import org.example.sink.MultiSink;
import org.example.sink.Sink;

public class LoggerFactory {
  private Config config;
  private Formatter formatter;
  private Sink sink;

  public LoggerFactory(Config config) throws ConfigException {
    this.config = config;

    Tokens sinks = Tokens.tokenize((String) this.config.getOr("log.sinks", "console"), ",");

    String filename = (String) this.config.getOr("log.file", "app.log");

    MultiSink sink = new MultiSink();
    for (String sinkType : sinks) {
      if (sinkType.equals("console")) {
        sink.addSink(new ConsoleSink());
      } else if (sinkType.equals("file")) {
        sink.addSink(new FileSink(filename));
      } else {
        throw new ConfigException("Unknown sink type: '" + sinkType + "' console");
      }
    }

    Formatter formatter = null;
    String formatType = (String) this.config.getOr("log.format", "pattern");

    if (formatType.equals("pattern")) {
      String pattern = (String) this.config.getOr("log.pattern", "[%t] [%l] %n: %m");
      formatter = new PatternFormatter(pattern);
    } else if (formatType.equals("json")) {
      formatter = new JsonFormatter();
    }

    String levelType = (String) this.config.getOr("log.level", "UNKNOWN");
    Logger.Level level = Logger.Level.fromString(levelType);

    if (!levelType.equals(level.toString())) {
      throw new ConfigException("Unknown level type: " + levelType);
    }

    Logger.setLogLevel(level);

    this.formatter = formatter;
    this.sink = new AsyncSink(sink);
  }

  public Logger create(String name) {
    return new Logger(name, this.formatter, this.sink);
  }
}
