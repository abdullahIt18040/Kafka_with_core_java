package com.sil.kafkademo;

import com.sil.kafkademo.consumerservicce.KafkaConsumer;
import com.sil.kafkademo.producerservice.KafkaProducerService;
import org.apache.kafka.clients.producer.*;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Properties;

@SpringBootApplication
public class KafkaDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(KafkaDemoApplication.class,
                args);
        KafkaProducerService.producer();
        KafkaConsumer.consumer();
    }



}
