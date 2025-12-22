package utils;

import java.io.InputStream;
import java.util.Properties;

import org.testng.annotations.AfterSuite;

public class Config {

    public boolean sendEmail;
    public String fromEmail;
    public String password;
    public String statusToEmails;
    public String failureToEmails;
    public String smtpHost;
    public String smtpPort;

    public Config() {
        try {
            Properties prop = new Properties();

            InputStream is = getClass()
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            if (is == null) {
                throw new RuntimeException("config.properties not found in classpath");
            }

            prop.load(is);

            sendEmail = Boolean.parseBoolean(prop.getProperty("sendEmail"));
            fromEmail = prop.getProperty("fromEmail");
            password = prop.getProperty("password");
            statusToEmails = prop.getProperty("statusToEmails");
            failureToEmails = prop.getProperty("failureToEmails");
            smtpHost = prop.getProperty("smtpHost");
            smtpPort = prop.getProperty("smtpPort");

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }
   

}
