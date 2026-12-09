package by.qatests.herokuapp.service;

import java.util.ResourceBundle;

public class TestConfigReader {

    public static String getValue(String property, String key) {
        ResourceBundle bundle = ResourceBundle.getBundle(System.getProperty(property));
        return bundle.getString(key);
    }
}
