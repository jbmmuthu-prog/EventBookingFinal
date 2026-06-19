import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTestUtility {
    private Properties prop;

    public BaseTestUtility(String filePath) throws IOException {
        FileInputStream fis = new FileInputStream("D:\\Bala\\Bala Personal\\Workspace\\JavaSel\\src.test.java\\config.properties");
        prop = new Properties();
        prop.load(fis);
    }

    public String getProperty(String key) {
        return prop.getProperty(key);
    }
}
