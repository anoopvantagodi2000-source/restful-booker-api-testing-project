package com.github.anoop2000.services;

import com.github.anoop2000.model.requests.AuthBodyRequestModel;
import io.restassured.response.Response;

public class AuthServices extends BaseService {
    private static final String endpoint = "/auth";

    public Response signup(AuthBodyRequestModel payload){
        return postRequest(payload,endpoint);
    }

}
