package com.chatapp.realtime_chat.entity;


public class UserResponse {

    private String username;
    private String status;


    public UserResponse(String username,String status){
        this.username=username;
        this.status=status;
    }


    public String getUsername(){
        return username;
    }


    public String getStatus(){
        return status;
    }

}