package factory.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {
    private Properties props;

    public Config(String filePath) throws IOException {
        props = new Properties();
        props.load(new FileInputStream(filePath));
    }

    public int getInt(String key, int defaultVal) {
        String val = props.getProperty(key, String.valueOf(defaultVal));
        return Integer.parseInt(val);
    }

    public long getLong(String key, long defaultVal) {
        String val = props.getProperty(key, String.valueOf(defaultVal));
        return Long.parseLong(val);
    }

    public boolean getBoolean(String key, boolean defaultVal) {
        String val = props.getProperty(key, String.valueOf(defaultVal));
        return Boolean.parseBoolean(val);
    }
}