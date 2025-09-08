package com.bank.core;

import java.io.InputStream;
import java.util.Properties;

public class Config {
  private static final Properties P = new Properties();
  static {
    try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
      if (in == null) throw new IllegalStateException("config.properties not found");
      P.load(in);
    } catch (Exception e) { throw new RuntimeException(e); }
  }
  public static String get(String key){ return System.getProperty(key, P.getProperty(key)); }
  public static int timeout(){ return Integer.parseInt(get("timeoutSeconds")); }
  public static boolean headless(){ return Boolean.parseBoolean(get("headless")); }
}
