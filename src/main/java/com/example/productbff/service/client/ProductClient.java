package com.example.productbff.service.client;

import com.example.productbff.config.FeignMultipartConfig;
import com.example.productbff.dto.request.ProductRequestDto;
import com.example.productbff.dto.response.ProductResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
@Component
@FeignClient(
        name = "product-ms",
        url = "http://localhost:8082",
        configuration = FeignMultipartConfig.class
)
public interface ProductClient {

    @GetMapping("/v1/products/{id}")
    ProductResponseDto getById(@PathVariable Long id);

    @GetMapping("/v1/products")
    List<ProductResponseDto> getAll();

    @PostMapping("/v1/products")
    ProductResponseDto create(@RequestBody ProductRequestDto dto);

    @PutMapping("/v1/products/{id}")
    ProductResponseDto update(@PathVariable Long id,
                              @RequestBody ProductRequestDto dto);

    @DeleteMapping("/v1/products/{id}")
    void delete(@PathVariable Long id);

    @PatchMapping("/v1/products/{id}/activate")
    ProductResponseDto activate(@PathVariable Long id);

    @PatchMapping("/v1/products/{id}/deactivate")
    ProductResponseDto deactivate(@PathVariable Long id);

    @PostMapping(value = "/v1/products/{id}/photo",
            consumes = "multipart/form-data")
    void uploadPhoto(@PathVariable Long id,
                     @RequestPart("file") MultipartFile file);
}
