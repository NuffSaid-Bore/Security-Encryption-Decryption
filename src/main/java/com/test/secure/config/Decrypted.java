package com.test.secure.config;

import org.jasypt.util.text.BasicTextEncryptor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Decrypted {
    public static void main(String[] args) {
        final Logger LOG = LogManager.getLogger(Decrypted.class.getName());
        try (InputStream input = Decrypted.class.getClassLoader()
                .getResourceAsStream("encrypted-values.properties")) {

            if (input == null) {
                throw new RuntimeException("Unable to find encrypted-values.properties");
            }

            Properties prop = new Properties();
            prop.load(input);

            String encryptionPassword = prop.getProperty("jasypt.encryptor.password");
            String encryptedValue = prop.getProperty("spring.security.user.password");

            if (encryptionPassword == null || encryptedValue == null) {
                throw new IllegalArgumentException("Missing required properties.");
            }

            if (encryptedValue.startsWith("ENC(") && encryptedValue.endsWith(")")) {
                encryptedValue = encryptedValue.substring(4, encryptedValue.length() - 1);
            }

            BasicTextEncryptor textEncryptor = new BasicTextEncryptor();
            textEncryptor.setPassword(encryptionPassword);

            String decryptedText = textEncryptor.decrypt(encryptedValue);
            LOG.info("Decrypted value: {}", decryptedText);

        } catch (IOException e) {
            LOG.error("{}--> An IOException occurred: {}", Decrypted.class.getName() , e);
        } catch (Exception e) {
            LOG.error("{}--> Failed to decrypt" , e.getMessage());
        }
    }
}

