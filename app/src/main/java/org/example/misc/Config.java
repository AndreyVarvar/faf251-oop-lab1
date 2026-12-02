package org.example.misc;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;

public class Config extends LinkedHashMap<String, Object> {
  public static class ConfigException extends RuntimeException {
    public ConfigException(String message) {
      super(message);
    }
  }

  private Logger logger = new Logger("Config");

  public static Config load(String filename) {
    return new Config(filename);
  }

  public Config(String filename) {
    Path path = Path.of(filename);

    String content = "";

    try {
      content = Files.readString(path);
    } catch (IOException e) {
      System.out.println("An error occured when trying to read from the following config file: " + filename);
      System.exit(1);
    }

    String[] lines = content.split("\n");
    for (int i = 0; i < lines.length; i++) {
      String line = lines[i].strip();

      if (line.length() == 0) {
        continue; // ignore empty line
      }

      String cleanLine = line.split("#")[0].strip(); // ignore comments
      if (cleanLine.length() == 0) {
        continue; // ignore line that is empty without comments
      }

      Tokens tokens = Tokens.tokenize(line, "="); // split by '='

      if (tokens.size() != 2) {
        error(i + 1, "invalid format");
        continue;
      }

      String key = tokens.get(0).strip();
      String value = tokens.get(1).strip();

      this.put(key, value);
    }
  }

  private void error(Integer line, String message) {
    logger.error("Error on line %: %", line, message);
  }

  public Object get(String key) {
    return this.get(key);
  }

  public Object getOr(String key, Object defaultValue) {
    return this.getOrDefault(key, defaultValue);
  }
}
