package com.vbbank.core;

import java.io.InputStream;
import java.util.Properties;

public final class Config {

    private static final Properties props = new Properties();

    static {
        try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new RuntimeException("config.properties not found in classpath (src/test/resources)");
            }
            props.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    private Config() {}

    public static String baseUrl() { return props.getProperty("baseURL"); }
    public static boolean headless() { return Boolean.parseBoolean(props.getProperty("headless", "false")); }
    public static String downloadDir() { return props.getProperty("download.dir", "downloads"); }
    public static int waitSeconds() { return Integer.parseInt(props.getProperty("explicit.wait.seconds", "45")); }
}
