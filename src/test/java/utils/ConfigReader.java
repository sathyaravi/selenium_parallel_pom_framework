package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

public class ConfigReader {

    private static final Properties prop = new Properties();

    static {
        try(InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")){

            if(in==null){

                throw new IllegalStateException("config.properties not found on the classpath ");
            }

            prop.load(in);

        }catch(IOException e){

            throw new IllegalStateException("Could not load config.properties file",e);

        }
    }

    public static String get(String key){

        String override = System.getProperty(key, System.getenv(key.toUpperCase().replace('.','_')));

        return override!=null ? override: prop.getProperty(key);

    }
}
