package Qlock;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public class Settings {


    public static final String FILES_PATH = System.getenv("APPDATA") + File.separator + "Qlock" + File.separator;
    private static final String SETTINGS_PATH = System.getenv("APPDATA") + File.separator + "Qlock" + File.separator + "settings.properties";
    private static final Properties properties = new Properties();

    static {
        ensureFileExists();
        load();
    }

    public static String get(String key) {return properties.getProperty(key);}
    public static void set(String key, String value) {properties.setProperty(key, value);}

    private static void ensureFileExists() {
        Path path = Paths.get(SETTINGS_PATH);
        if (Files.notExists(path)) {
            System.out.println("Settings datei nicht gefunden. Standard Werte werden erzeugt.");
            properties.setProperty("DEFAULT_PATTERNTYPE", FILES_PATH + File.separator + "Normal_PatternType" + File.separator +  "Normal_PatternType.csv");
            properties.setProperty("DEFAULT_PATTERN", FILES_PATH + File.separator + "Normal_PatternType" + File.separator +  "Normal_Pattern.csv");
            save();
        }
    }

    public static void save() {
        try (OutputStream outputStream = new FileOutputStream(SETTINGS_PATH)) {
            properties.store(outputStream, "Einstellungen");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void load() {
        try (InputStream inputStream = new FileInputStream(SETTINGS_PATH)) {
            properties.load(inputStream);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
