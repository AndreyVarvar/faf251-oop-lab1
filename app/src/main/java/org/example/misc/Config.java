package org.example.misc;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Config extends HashMap<String, Object> {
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

      // we need to support the following formats:
      // - integers
      // contain only numerical symbols (0-9)
      //
      // - strings
      // stats with " and ends with "
      //
      // - arrays
      // starts with [ and ends with ], can contain only integers, strings and lists,
      // all
      // separated by commas. An array can only be of one type: either only integers
      // or only strings or only lists

      if (tokens.size() != 2) {
        error(i + 1, "invalid format");
        continue;
      }

      String key = tokens.get(0).strip();
      String value = tokens.get(1).strip();

      if (key.isBlank() || value.isBlank()) {
        error(i + 1, "no key or value specified");
      }

      Type type = identify(value);

      if (type == Type.INTEGER) {
        Integer intValue = parseInteger(value);
        if (intValue == null) {
          error(i + 1, "invalid numeric type");
          continue;
        }
        this.put(key, intValue);
      } else if (type == Type.STRING) {
        String stringValue = parseString(value);
        if (value == null) {
          error(i + 1, "invalid string type");
          continue;
        }
        this.put(key, stringValue);
      } else if (type == Type.LIST) {
        List<Object> listValue = parseList(value);
        if (listValue == null) {
          error(i + 1, "invalid list type");
          continue;
        }
        this.put(key, listValue);
      }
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

  private List<Object> parseList(String str) {
    if (str == null || str.isBlank()) {
      return null;
    }

    str = str.strip();

    if (str.charAt(0) != '[') {
      return null;
    }

    str = str.replaceFirst("\\[", "");

    if (str.charAt(str.length() - 1) != ']') {
      return null;
    }

    str = str.substring(0, str.length() - 1);

    Tokens elements = Tokens.tokenize(str, ",");

    if (elements.size() == 0) {
      return List.of();
    }

    Type type = identify(elements.get(0));

    if (type == Type.UNKNOWN) {
      return null;
    }

    ArrayList<Object> result = new ArrayList<>();

    for (String element : elements) {
      if (type != identify(element)) {
        return null; // error
      }

      if (type == Type.INTEGER) {
        result.add(parseInteger(element));
      } else if (type == Type.STRING) {
        result.add(parseString(element));
      } else if (type == Type.LIST) {
        result.add(parseList(element));
      }
    }
    return result;
  }

  private static enum Type {
    STRING,
    INTEGER,
    LIST,
    UNKNOWN
  }

  private Type identify(String str) {
    Character first = str.charAt(0);

    if (first >= '0' && first <= '9') {
      return Type.INTEGER;
    } else if (first == '"') {
      return Type.STRING;
    } else if (first == '[') {
      return Type.LIST;
    }

    return Type.UNKNOWN;
  }

  private Integer parseInteger(String str) {
    if (str == null || str.isBlank()) {
      return null;
    }

    str = str.strip();

    try {
      return Integer.parseInt(str);
    } catch (NumberFormatException e) {
      return null;
    }
  }

  private String parseString(String str) {
    if (str == null || str.isBlank()) {
      return null;
    }

    str = str.strip();

    str = str.substring(1, str.length() - 1);

    return str;
  }
}
