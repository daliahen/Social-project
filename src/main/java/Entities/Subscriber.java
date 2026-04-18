package Entities;

import Controllers.RealTimeController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;

public class Subscriber {

    private SseEmitter channel;
    private String name;

    public Subscriber(String name) {
        this.name = name;
        this.channel = new SseEmitter(1000 * 60 * 10L);
        this.channel.onError((event)->{
            System.out.println("error in channel");
            RealTimeController.removeSubscriber(this);
        });

        this.channel.onCompletion(()->{
            RealTimeController.removeSubscriber(this);
            System.out.println("The subscriber " + this.name + " was removed ");
        });

        this.channel.onTimeout(() -> {
            RealTimeController.removeSubscriber(this);
            System.out.println("The subscriber " + this.name + " was timeouted ");
        });
    }

    public void sendMessage(String message) {
        try {
            this.channel.send(message);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public SseEmitter getChannel() {
        return channel;
    }

    public void setChannel(SseEmitter channel) {
        this.channel = channel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
