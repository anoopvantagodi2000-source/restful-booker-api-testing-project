package com.github.anoop2000.services;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseService {
    private static final String baseURI = "https://restful-booker.herokuapp.com";
    private RequestSpecification rs;

    public BaseService(){
        this.rs = RestAssured
                .given()
                .baseUri(BaseService.baseURI)
                .contentType(ContentType.JSON);

    }
    public Response postRequest(Object payload, String endpoint){
        return this.rs.body(payload).post(endpoint);
    }
    public Response getRequest(String endpoint){
        return this.rs.get(endpoint);
    }
    public Response getRequest(String endpoint,int id){
        return this.rs.pathParam("id",id).get(endpoint);
    }
    public Response putRequest(Object payload,String endpoint, String id,String cookies){
        return this.rs.cookie("token",cookies).pathParam("id",id).body(payload).put(endpoint);
    }
    public Response deleteRequest(String id, String token,String endpoint){
        return this.rs.cookie("token",token).pathParam("id",id).delete(endpoint);
    }
}
