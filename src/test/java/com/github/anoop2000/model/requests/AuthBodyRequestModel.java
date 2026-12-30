package com.github.anoop2000.model.requests;

public class AuthBodyRequestModel {
    private String username;
    private String password;
    public AuthBodyRequestModel(){
    }
    public AuthBodyRequestModel(String username,String password){
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "AuthBodyRequestModel{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
