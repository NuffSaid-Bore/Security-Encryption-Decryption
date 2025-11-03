package com.test.secure.config;


import org.jasypt.util.text.BasicTextEncryptor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Encryptor {
    public static void main(String[] args) {
        final Logger LOG = LogManager.getLogger(Encryptor.class.getName());
        try (InputStream input = Encryptor.class.getClassLoader()
                .getResourceAsStream("encrypted-values.properties")) {

            if (input == null) {
                throw new RuntimeException("Unable to find encrypted-values.properties");
            }

            Properties prop = new Properties();
            prop.load(input);

            String password = prop.getProperty("jasypt.encryptor.password");
            String valueToEncrypt = prop.getProperty("encrypt.this.value");

            if (password == null || valueToEncrypt == null) {
                throw new IllegalArgumentException("Missing required properties in encrypted-values.properties");
            }

            BasicTextEncryptor textEncryptor = new BasicTextEncryptor();
            textEncryptor.setPassword(password);

            String encryptedText = textEncryptor.encrypt(valueToEncrypt);
            LOG.info("ENC({})", encryptedText);

        } catch (IOException ex) {
            LOG.error("{}--> An IOException occurred: {}", Encryptor.class.getName() , ex);
        }
    }
}

