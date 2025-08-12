package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertyFileReader {
    private Properties getDataStream(String fileName){

        ClassLoader classloader = getClass().getClassLoader();
        InputStream inputStream = classloader.getResourceAsStream(fileName+".properties");

        Properties prop = new Properties();
        try {
            prop.load(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return prop;
    }

    public String getData(String fileName, String key){

        return getDataStream(fileName).getProperty(key);
    }
}
