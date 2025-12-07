package com.mdd.admin.config.mqttConfig;

import org.eclipse.paho.client.mqttv3.*;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
import org.junit.Test;

import java.util.concurrent.CountDownLatch;


public class MqttPahoTest {

    private static final String SERVER_URI = "tcp://192.168.31.190:1883";  // MQTT 服务器地址
    private static final String CLIENT_ID = "TEST";                  // 客户端ID，唯一标识

    @Test
    public void receiveMessage() {

        CountDownLatch latch = new CountDownLatch(1);

        try {

            MqttClient mqttClient = new MqttClient(SERVER_URI, CLIENT_ID, new MemoryPersistence());


            MqttConnectOptions options = new MqttConnectOptions();
            options.setUserName("MQTT1");
            options.setPassword("123456".toCharArray());
            options.setCleanSession(true);



            mqttClient.setCallback(new MqttCallback() {
                @Override
                public void connectionLost(Throwable cause) { // 连接丢失处理
                    System.out.println("连接断开: " + cause.getMessage());
                }

                @Override
                public void messageArrived(String topic, MqttMessage message) throws Exception { // 接收消息处理
                    System.out.println("接收到消息 - 主题: " + topic);
                    byte[] payload = message.getPayload();
                    System.out.println("消息内容: " + new String(payload));
                }

                @Override
                public void deliveryComplete(IMqttDeliveryToken token) { // 消息传输完毕
                    System.out.println("消息传输完毕");
                }
            });


            mqttClient.connect(options);
            System.out.println("成功连接到 MQTT 服务器");


            mqttClient.subscribe("temp" , 2); // 订阅 "java/b"，QoS 等级为 2
            System.out.println("成功订阅主题: temp");
            mqttClient.subscribe("rh" , 2); // 订阅 "java/b"，QoS 等级为 2
            System.out.println("成功订阅主题: rh");


            latch.await();
        } catch (MqttException e) {
            System.err.println("连接或订阅失败: " + e.getMessage());
            e.printStackTrace();
        } catch (InterruptedException e) {
            System.err.println("程序被中断: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
