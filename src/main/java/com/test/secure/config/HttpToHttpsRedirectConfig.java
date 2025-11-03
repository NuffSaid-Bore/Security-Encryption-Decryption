//package com.test.secure.config;
//
//import org.apache.catalina.connector.Connector;
//import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
//import org.springframework.boot.web.servlet.server.ServletWebServerFactory;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class HttpToHttpsRedirectConfig {
//
//    @Bean
//    public ServletWebServerFactory servletContainer() {
//        TomcatServletWebServerFactory tomcat = new TomcatServletWebServerFactory();
//
//        // Add HTTP connector on port 8080 to redirect to HTTPS
//        Connector httpConnector = new Connector(TomcatServletWebServerFactory.DEFAULT_PROTOCOL);
//        httpConnector.setScheme("http");
//        httpConnector.setPort(8080);
//        httpConnector.setSecure(false);
//        httpConnector.setRedirectPort(8443); // Redirect to HTTPS port
//
//        tomcat.addAdditionalTomcatConnectors(httpConnector);
//        return tomcat;
//    }
//}
