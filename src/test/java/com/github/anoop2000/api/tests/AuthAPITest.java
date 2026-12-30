package com.github.anoop2000.api.tests;

import com.github.anoop2000.model.requests.AuthBodyRequestModel;
import com.github.anoop2000.model.response.SignupResponseModel;
import com.github.anoop2000.services.AuthServices;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class AuthAPITest {
    @Test
    void signupWithValidUserNameAndValidPassword(){
        AuthBodyRequestModel authBodyRequestModel = new AuthBodyRequestModel(
                "admin", "password123");
        AuthServices as = new AuthServices();
        Response response =as.signup(authBodyRequestModel);
        SignupResponseModel signupResponseModel = response.as(SignupResponseModel.class);
        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNotNull(signupResponseModel.getToken());
    }
    @Test
    void signupWithInvalidUserNameAndValidPassword(){
        AuthBodyRequestModel authBodyRequestModel = new AuthBodyRequestModel(
                "anoop", "password123");
        AuthServices as = new AuthServices();
        Response response =as.signup(authBodyRequestModel);
        SignupResponseModel signupResponseModel = response.as(SignupResponseModel.class);
        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNull(signupResponseModel.getToken());
        Assertions.assertEquals("Bad credentials",signupResponseModel.getReason());
    }
    @Test
    void signupWithValidUserNameAndInvalidPassword(){
        AuthBodyRequestModel authBodyRequestModel = new AuthBodyRequestModel(
                "admin", "password");
        AuthServices as = new AuthServices();
        Response response =as.signup(authBodyRequestModel);
        SignupResponseModel signupResponseModel = response.as(SignupResponseModel.class);
        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNull(signupResponseModel.getToken());
        Assertions.assertEquals("Bad credentials",signupResponseModel.getReason());

    }
    @Test
    void signupWithInvalidUserNameAndInvalidPassword(){
        AuthBodyRequestModel authBodyRequestModel = new AuthBodyRequestModel(
                "anoop", "password");
        AuthServices as = new AuthServices();
        Response response =as.signup(authBodyRequestModel);
        SignupResponseModel signupResponseModel = response.as(SignupResponseModel.class);
        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNull(signupResponseModel.getToken());
        Assertions.assertEquals("Bad credentials",signupResponseModel.getReason());

    }
    @Test
    void signupWithEmptyUserNameAndEmptyPassword(){
        AuthBodyRequestModel authBodyRequestModel = new AuthBodyRequestModel(
                "", "");
        AuthServices as = new AuthServices();
        Response response =as.signup(authBodyRequestModel);
        SignupResponseModel signupResponseModel = response.as(SignupResponseModel.class);
        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNull(signupResponseModel.getToken());
        Assertions.assertEquals("Bad credentials",signupResponseModel.getReason());
    }
    @Test
    void signupWithEmptyJsonPayLoad(){
        AuthBodyRequestModel authBodyRequestModel = new AuthBodyRequestModel();
        AuthServices as = new AuthServices();
        Response response =as.signup(authBodyRequestModel);
        SignupResponseModel signupResponseModel = response.as(SignupResponseModel.class);
        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNull(signupResponseModel.getToken());
        Assertions.assertEquals("Bad credentials",signupResponseModel.getReason());
    }
}
