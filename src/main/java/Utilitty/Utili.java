package Utilitty;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Utili {
    public static String getPFData(String key) throws IOException {
        FileInputStream file=new FileInputStream("C:\\Users\\admin\\IdeaProjects\\Say_l\\src\\main\\java\\Utilitty\\proprty.properties");

        Properties p=new Properties();
        p.load(file);

        String value = p.getProperty(key);
        return value;
    }
}
