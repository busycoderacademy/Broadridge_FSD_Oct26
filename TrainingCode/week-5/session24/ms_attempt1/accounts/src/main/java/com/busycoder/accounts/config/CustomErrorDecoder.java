package com.busycoder.accounts.config;

import com.busycoder.accounts.exceptions.ResourceNotFoundException;
import feign.Response;
import feign.Util;
import feign.codec.ErrorDecoder;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

//
//@Component
//public class CustomErrorDecoder implements ErrorDecoder {
//
//    @Override
//    public Exception decode(String methodKey, Response response) {
//
//        switch (response.status()) {
//            case 400:
//                return new RuntimeException("Bad Request");
//
//            case 404:
//                return new ResourceNotFoundException("Resource is not found");
//
//            case 401:
//                return new RuntimeException("Unauthorized");
//
//            default:
//                return new Exception("Generic error: " + response.status());
//        }
//    }
//}
@Component
public class CustomErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {

        String errorMessage = "Unknown error";

        try {
            if (response.body() != null) {
                errorMessage = Util.toString(
                        response.body().asReader(StandardCharsets.UTF_8)
                );
            }
        } catch (IOException e) {
            errorMessage = "Unable to read error response";
        }

        switch (response.status()) {

            case 404:
                return new ResourceNotFoundException(errorMessage);

            case 401:
                return new RuntimeException(errorMessage);

            default:
                return new RuntimeException(
                        "Service error: " + errorMessage
                );
        }
    }
}