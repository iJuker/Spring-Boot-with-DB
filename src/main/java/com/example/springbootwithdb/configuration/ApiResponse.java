package com.example.springbootwithdb.configuration;


public record ApiResponse<T>(int status, T data, String message) {

}
