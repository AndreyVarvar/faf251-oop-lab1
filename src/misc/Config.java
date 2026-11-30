package src.misc;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class Config {
  Map<String, Object> config = new HashMap<>();

  Config(String filename) {
    Path path = Path.of(filename);

    String content = "";

    try {
      content = Files.readString(path);
    } catch (IOException e) {
      System.out.println("An error occured when trying to read from the following config file: " + filename);
      e.printStackTrace();
      System.exit(1);
    }

    for (String line : content.split("\n")) {
      System.out.println(line);
    }
  }
}
