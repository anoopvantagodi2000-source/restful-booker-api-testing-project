package com.github.anoop2000.model.response;

public class SignupResponseModel {
    private String token;
    private String reason;
    public SignupResponseModel(){}
    public SignupResponseModel(String tokens) {
        this.token = tokens;
    }
    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
    public String getToken() {
        return token;
    }

    public void setTokens(String tokens) {
        this.token = token;
    }

    @Override
    public String toString() {
        return "SignupResponseModel{" +
                "tokens='" + token + '\'' +
                '}';
    }
}
