package com.bank.framework.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties props;

    public static void loadInfo() throws IOException {
        try(FileInputStream fis = new FileInputStream("src/test/resources/config.properties")){
            props = new Properties();
            props.load(fis);
        }
        catch(IOException e){
            throw new RuntimeException("File Not found config ----#");
        }
    }

    public static String get(String key){
        return props.getProperty(key);
    }

}
