package org.example.lab3;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.List;

import org.example.Lab3;

import com.google.gson.Gson;

public class JsonCarReader implements CarReader {
  @Override
  public List<Car> read(String filename) {
    Gson gson = new Gson();

    List<Car> cars = List.of();

    try (Reader reader = new FileReader(filename)) {
      Car[] carArray = gson.fromJson(reader, Car[].class);
      cars = List.of(carArray);
    } catch (IOException e) {
      Lab3.logger.error("Error reading file '%'", filename);
    }

    return cars;
  }
}
