package com.example.libaryexample.api;

import lombok.Builder;

@Builder
public record BookResponse(
        String name,
        String description,
        String ean
) {
}
