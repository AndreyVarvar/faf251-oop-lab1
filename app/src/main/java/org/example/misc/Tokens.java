package org.example.misc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Tokens implements Iterable<String> {
  public ArrayList<String> tokens = new ArrayList<>();

  public static Tokens tokenize(String s, String splitPattern) {
    String[] tokens = s.split(splitPattern);

    return new Tokens(List.of(tokens));
  }

  public Tokens(List<String> tokens) {
    for (String token : tokens) {
      String strippedToken = token.strip();
      if (token.length() == 0) {
        continue;
      }

      this.tokens.add(strippedToken);
    }
  }

  public String getOr(int index, String defaultVal) {
    if (this.tokens.size() <= index) {
      return defaultVal;
    }

    return this.get(index);
  }

  public int size() {
    return this.tokens.size();
  }

  public String get(int index) {
    return this.tokens.get(index);
  }

  public String join(String joinString) {
    if (this.size() == 0) {
      return "";
    }

    String result = this.tokens.get(0);

    for (int i = 1; i < this.tokens.size(); i++) {
      String token = this.tokens.get(i);
      if (token.length() == 0)
        continue;

      result += joinString;
      result += token;
    }

    return result;
  }

  public void print() {
    System.out.println("{" + String.join(", ", this.tokens) + "}");
  }

  @Override
  public Iterator<String> iterator() {
    return this.tokens.iterator();
  }
}
