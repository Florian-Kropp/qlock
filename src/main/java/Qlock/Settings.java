package Qlock;
import java.io.*;
import java.util.Properties;

public class Settings {

    public static final String FILES_PATH = System.getenv("APPDATA") + File.separator + "Qlock" + File.separator;
    private static final String SETTINGS_PATH = System.getenv("APPDATA") + File.separator + "Qlock" + File.separator + "settings.properties";
    private static final Properties properties = new Properties();

    static {
        new File(FILES_PATH).mkdirs();
        File file = new File(SETTINGS_PATH);
        if (file.exists()) {
            load();
        } else {
            setDefaults();
            save();
        }
    }

    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            setDefaults();
            value = properties.getProperty(key);
        }
        return (value != null) ? value : "";
    }
    public static void set(String key, String value) {properties.setProperty(key, value);}

    public static void setDefaults() {
        System.out.println("Settings datei nicht gefunden. Standard Werte werden erzeugt.");
        properties.setProperty("DEFAULT_DIR", "");
        properties.setProperty("NORMAL_DIR", FILES_PATH + "Normal");
        properties.setProperty("ADVANCED_DIR", FILES_PATH + "Advanced");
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
