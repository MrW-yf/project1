//package com.mdd.admin.config.mqttConfig;
//
//
//import org.eclipse.paho.client.mqttv3.MqttClient;
//import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
//import org.eclipse.paho.client.mqttv3.MqttException;
//import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class MqttConfig {
//
//    @Value("${mqtt.server-uri}")
//    private String serverUri;
//
//    @Value("${mqtt.client-id}")
//    private String clientId;
//
//    @Value("${mqtt.username}")
//    private String username;
//
//    @Value("${mqtt.password}")
//    private String password;
//
//    @Bean
//    public MqttConnectOptions mqttConnectOptions() {
//        MqttConnectOptions options = new MqttConnectOptions();
//        options.setUserName(username);
//        options.setPassword(password.toCharArray());
//        options.setCleanSession(true);
//        return options;
//    }
//
//    @Bean
//    public MqttClient mqttClient(MqttConnectOptions options) throws MqttException {
//        MqttClient mqttClient = new MqttClient(serverUri, clientId, new MemoryPersistence());
//        mqttClient.connect(options);
//        return mqttClient;
//    }
//}