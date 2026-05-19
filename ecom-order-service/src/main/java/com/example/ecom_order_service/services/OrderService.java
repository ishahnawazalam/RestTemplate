package com.example.ecom_order_service.services;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    private final RestTemplate restTemplate;

    public OrderService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String placeOrder(String productId){

        // Calling inventory service to check stock
        String response1 = restTemplate.getForObject(
                "http://localhost:8081/inventory/" + productId,
                String.class
        );

        return "IN STOCK".equals(response1) ? "Order Placed Successfully" : "Product Out of Stock";





    }
}

// By Using RestTemplate we need to call inventory service to check stock
// There are many methods in RestTemplate. It is basically a method based approach.
// getForObject mei url denge and productId ko append kar denge , and kya return ka rha hai uska type de denge.
// get ke liye getForObject , post ke liye postForObject, patch ke liye patchForObject, etc.

/*
 => Why depreciated ?
 - Outdated API design: It uses an older API style with multiple overloaded methods, making it less intuitive compared to modern fluent APIs.
 - Difficult to extend and maintain : Overtime, RestTemplate became difficult to evolve because of its large and complex API.
 - Not suitable for modern scalable systems : Modern microservices require non-blocking(agar ek service call krti hai dusre service ko to response ke liye wait naa krna pare phla service ko. This is what non-blocking means) and scalable communication , which RestTemplate doesn't support.
 - So replaced by RestClient (sync) and WebClient(async)
 - RestClient is new way of doing inter-service communication(sync) which follows fluent API.
*/

/*
=> RestClient Notes
- It is a synchronous HTTP clien that provides a fluent API to perform requests. it serves as an abstraction over HTTP libraries, and handles conversion of HTTP request and response content to and from higher level Java Objects.
- A fluent API is a way of writing code where methods are chained together to form a readable flow -- almost like a sentence.
- Fluent APIS are not about writing less code -- they are about writing more readable and structured code.
- It's an interface and provide multiple method.
- In order to create a RestClient, there is a method called create() which return "DefaultRestClientBuilder().build()". This shortcut method is provided by RestClient.
- It also exposes builder for setting custom Client Request Factories and many more things visit docs of RestClient.
- .body() mei whi jayega jo return kar rhe hai.
- You must catch response of retrieve(execute) by using .body(). And if u don't want to catch it then use .toBodilessEntity()
- Instead of .body(), you can use of toEntity() for Response Entity ke liye.
 */
