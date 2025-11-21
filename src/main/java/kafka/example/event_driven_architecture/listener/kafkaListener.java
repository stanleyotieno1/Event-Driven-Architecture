package kafka.example.event_driven_architecture.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class kafkaListener {

    @KafkaListener(
        topics = "amigoscode", 
        groupId = "groupId",
        containerFactory = "factory")
    void listener(String data){
        System.out.println("Listener received: " + data + " 🎉");
    }
    
}
