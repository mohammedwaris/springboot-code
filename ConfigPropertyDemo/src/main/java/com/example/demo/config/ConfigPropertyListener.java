package com.example.demo.config;

import learning.jna.credenumerate.GenericWindowsCredentials;
import learning.jna.credenumerate.WindowsCredentialManager;
import org.springframework.boot.context.event.ApplicationEnvironmentPreparedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.PropertiesPropertySource;
import java.util.Properties;

public class ConfigPropertyListener implements ApplicationListener<ApplicationEnvironmentPreparedEvent> {

    @Override
    public void onApplicationEvent(ApplicationEnvironmentPreparedEvent event) {
        ConfigurableEnvironment environment = event.getEnvironment();
        WindowsCredentialManager wcm = new WindowsCredentialManager();
        GenericWindowsCredentials gwc = wcm.getByTargetName("testdb");
        String dbPassword = gwc.getPassword();
        Properties properties = new Properties();
        properties.put("db.password", dbPassword);
        environment.getPropertySources().addFirst(new PropertiesPropertySource("myProperties", properties));
    }
}
