package com.wikimedia.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wikimedia.consumer.entity.WikimediaData;
import com.wikimedia.consumer.repository.WikimediaDataRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaDatabaseConsumer {

    private static Logger LOGGER = LoggerFactory.getLogger(KafkaDatabaseConsumer.class);
    private WikimediaDataRepository wikimediaDataRepository;

    public KafkaDatabaseConsumer(WikimediaDataRepository wikimediaDataRepository) {
        this.wikimediaDataRepository = wikimediaDataRepository;
    }

    @KafkaListener(
            topics="wikimedia_recentchange",
            groupId = "eventConsumerGroup"
    )
    public void consume(String message) {
        LOGGER.info("Event Received !! : {}", message);
        WikimediaData wikimediaData = new WikimediaData();
        wikimediaData.setWikiEventData(message);

        wikimediaDataRepository.save(wikimediaData);
    }

}
