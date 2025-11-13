package com.sil.kafkademo.consumerservicce;

import org.apache.kafka.clients.consumer.ConsumerConfig;

import org.apache.kafka.common.TopicPartition;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.stereotype.Service;
import    org.apache.kafka.clients.consumer.* ;

import java.time.Duration;
import java.util.List;
import java.util.Properties;


public class KafkaConsumer {
    public  static void consumer()
    {
        String TOPIC_NAME = "my-first-topic";
        Properties props = new Properties();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, List.of("localhost:9092"));
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,StringDeserializer.class);
        props.put(ConsumerConfig.GROUP_ID_CONFIG,"my-group");
        org.apache.kafka.clients.consumer.KafkaConsumer<String,String> consumer = new org.apache.kafka.clients.consumer.KafkaConsumer<>(props);
//        consumer.subscribe(List.of(TOPIC_NAME,"my-first-topic2"));
       consumer.assign(List.of(new TopicPartition(TOPIC_NAME,0),
                new TopicPartition("Demo2-topic",0),
                new TopicPartition("Demo2-topic",2)
                ));
       consumer.seekToBeginning(
             List.of(new TopicPartition("Demo2-topic",0))
       );
//        ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(1000));

   while (true)
   {
       ConsumerRecords<String, String> records =  consumer.poll(Duration.ofMillis(1000));
     for(var record:records)
     {
         System.out.println("111111111111111111111111111111111111111111111111111");
         System.out.println("Topic is " + record.topic()+" Received message:1111111111111111111111111111111111 " + record.value() +
                 " | partition=" + record.partition() +
                 " | offset=" + record.offset());
     }

     }
   }


    }



