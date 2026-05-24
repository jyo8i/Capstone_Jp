package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Persists registered user credentials across Cucumber scenarios (each scenario gets a new browser).
 */
public class TestDataStore {
    private static final String FILE_PATH = "target/registered-user.properties";
    private static String cachedName;
    private static String cachedEmail;

    public static void saveRegisteredUser(String name, String email) {
        cachedName = name;
        cachedEmail = email;
        Properties props = new Properties();
        props.setProperty("name", name);
        props.setProperty("email", email);
        File file = new File(FILE_PATH);
        file.getParentFile().mkdirs();
        try (FileOutputStream out = new FileOutputStream(file)) {
            props.store(out, "Registered test user");
        } catch (IOException e) {
            throw new RuntimeException("Failed to save test user data", e);
        }
    }

    public static String getRegisteredName() {
        if (cachedName != null) {
            return cachedName;
        }
        loadFromFile();
        return cachedName;
    }

    public static String getRegisteredEmail() {
        if (cachedEmail != null) {
            return cachedEmail;
        }
        loadFromFile();
        return cachedEmail;
    }

    public static boolean hasRegisteredUser() {
        return getRegisteredEmail() != null && !getRegisteredEmail().isEmpty();
    }

    public static void clear() {
        cachedName = null;
        cachedEmail = null;
        File file = new File(FILE_PATH);
        if (file.exists()) {
            file.delete();
        }
    }

    private static void loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return;
        }
        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream(file)) {
            props.load(in);
            cachedName = props.getProperty("name");
            cachedEmail = props.getProperty("email");
        } catch (IOException e) {
            throw new RuntimeException("Failed to load test user data", e);
        }
    }
}
