package com.stationmeteo.station_meteo.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.stationmeteo.station_meteo.model.Capteur;
import com.stationmeteo.station_meteo.model.Mesure;
import com.stationmeteo.station_meteo.repository.CapteurRepository;
import com.stationmeteo.station_meteo.repository.MesureRepository;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.core.MessageProducer;
import org.springframework.integration.mqtt.core.DefaultMqttPahoClientFactory;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.support.DefaultPahoMessageConverter;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;

import java.time.LocalDateTime;
import java.util.Optional;

@Configuration
public class MqttConfig {

    private static final String BROKER_URL = "tcp://localhost:1883";
    private static final String CLIENT_ID = "spring-station-meteo-client";
    private static final String TOPIC = "meteo/capteur/+/data";

    private final CapteurRepository capteurRepository;
    private final MesureRepository mesureRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public MqttConfig(CapteurRepository capteurRepository, MesureRepository mesureRepository) {
        this.capteurRepository = capteurRepository;
        this.mesureRepository = mesureRepository;
    }

    @Bean
    public MqttPahoClientFactory mqttClientFactory() {
        DefaultMqttPahoClientFactory factory = new DefaultMqttPahoClientFactory();
        MqttConnectOptions options = new MqttConnectOptions();
        options.setServerURIs(new String[]{BROKER_URL});
        options.setAutomaticReconnect(true);
        options.setCleanSession(true);
        factory.setConnectionOptions(options);
        return factory;
    }

    @Bean
    public MessageChannel mqttInputChannel() {
        return new DirectChannel();
    }

    @Bean
    public MessageProducer inbound() {
        MqttPahoMessageDrivenChannelAdapter adapter =
                new MqttPahoMessageDrivenChannelAdapter(CLIENT_ID, mqttClientFactory(), TOPIC);
        adapter.setCompletionTimeout(5000);
        adapter.setConverter(new DefaultPahoMessageConverter());
        adapter.setQos(1);
        adapter.setOutputChannel(mqttInputChannel());
        System.out.println("[MQTT] Connexion au broker " + BROKER_URL + " et abonnement au topic : " + TOPIC);
        return adapter;
    }

    @Bean
    @ServiceActivator(inputChannel = "mqttInputChannel")
    public MessageHandler handler() {
        return message -> {
            String topic = (String) message.getHeaders().get("mqtt_receivedTopic");
            String payload = message.getPayload().toString();
            System.out.println("[MQTT REÇU] " + topic + " -> " + payload);

            try {
                JsonNode json = objectMapper.readTree(payload);
                String sensorId = json.get("sensorId").asText();
                double temperature = json.get("temperature").asDouble();
                double humidity = json.get("humidity").asDouble();

                Optional<Capteur> capteurOpt = capteurRepository.findById(sensorId);
                if (capteurOpt.isPresent()) {
                    Mesure mesure = new Mesure(temperature, humidity, LocalDateTime.now(), capteurOpt.get());
                    mesureRepository.save(mesure);
                    System.out.println("[MYSQL] Mesure enregistrée pour le capteur " + sensorId);
                } else {
                    System.out.println("[ATTENTION] Capteur inconnu en base : " + sensorId);
                }
            } catch (Exception e) {
                System.err.println("[ERREUR JSON] Impossible de lire le message : " + e.getMessage());
            }
        };
    }
}