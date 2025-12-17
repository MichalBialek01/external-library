package com.example.libaryexample.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/api")
public class BookRestClient {

    @GetMapping("/book")
    public  BookResponse getBookResponse(){
        return BookResponse.builder()
                .name("sample book name")
                .description("some description")
                .ean("someEan")
                .build();

    }

}
