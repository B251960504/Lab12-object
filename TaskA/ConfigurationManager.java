package TaskA;

public class ConfigurationManager {
    private static ConfigurationManager instance;
    private String configValue;

    private ConfigurationManager() {
        this.configValue = "Undsen tohirgoo achaallaa";
    }

    public static ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }

    public String getConfigValue() {
        return configValue;
    }
}