package com.example.user.factory;

import com.example.user.controller.response.GeneralResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

public class ResponseFactory {

    public static final String SUCCESS_CODE = "success";

    public ResponseFactory() {
        //default constructor
    }

    public <T> ResponseEntity<GeneralResponse<T>> success(T data) {
        GeneralResponse<T> responseObject = new GeneralResponse<>();
        responseObject.setCode(SUCCESS_CODE);
        responseObject.setData(data);
        return ResponseEntity.ok(responseObject);
    }

    public <T> ResponseEntity<GeneralResponse<T>> error(HttpStatus httpStatus, String errorCode, T data) {
        GeneralResponse<T> responseObject = new GeneralResponse<>();
        responseObject.setCode(errorCode);
        responseObject.setData(data);
        return new ResponseEntity<>(responseObject, httpStatus);
    }
}
