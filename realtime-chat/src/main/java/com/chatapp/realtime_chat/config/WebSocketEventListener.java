package com.chatapp.realtime_chat.config;


import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.*;

import com.chatapp.realtime_chat.service.UserStatusService;


@Component
public class WebSocketEventListener {


private final UserStatusService statusService;


public WebSocketEventListener(
        UserStatusService statusService
){
    this.statusService=statusService;
}



@EventListener
public void handleConnect(
        SessionConnectedEvent event
){


    StompHeaderAccessor accessor =
            StompHeaderAccessor.wrap(event.getMessage());


    String username =
            accessor.getUser().getName();


    statusService.updateStatus(
            username,
            "ONLINE"
    );

}




@EventListener
public void handleDisconnect(
        SessionDisconnectEvent event
){


    StompHeaderAccessor accessor =
            StompHeaderAccessor.wrap(event.getMessage());


    if(accessor.getUser()!=null){

        String username =
            accessor.getUser().getName();


        statusService.updateStatus(
            username,
            "OFFLINE"
        );

    }

}


}