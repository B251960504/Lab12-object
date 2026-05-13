package TaskA;

public class ProgramA {
    public static void main(String[] args) {
        ConfigurationManager config1 = ConfigurationManager.getInstance();
        ConfigurationManager config2 = ConfigurationManager.getInstance();
        
        System.out.println("config1 bolon config2 ni neg object mon uu? : " + (config1 == config2));
    }
}