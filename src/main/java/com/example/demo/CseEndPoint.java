package com.example.demo;

import org.example.user.GetGreetingRequest;
import org.example.user.GetGreetingResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class CseEndPoint {
	private static final String NAMESPACE_URI = "http://www.example.org/user";

    private final CseService greetingService;

    public CseEndPoint(CseService greetingService) {
        this.greetingService = greetingService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getGreetingRequest")
    @ResponsePayload  
    public GetGreetingResponse getGreeting(@RequestPayload GetGreetingRequest request) {
        GetGreetingResponse response = new GetGreetingResponse();
        response.setMessage(greetingService.createGreeting(request.getName()));
        return response;
    }

}
