package edu.anant.WebSocket_Demp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry){
        // Client connection here
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*") // <-- changed this line
                .withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry){
        // Prefix for sending message (Client -> Server)
        registry.setApplicationDestinationPrefixes("/app");

        // Prefix for subscriptions (Server -> Client)
        registry.enableSimpleBroker("/topic");
    }
}