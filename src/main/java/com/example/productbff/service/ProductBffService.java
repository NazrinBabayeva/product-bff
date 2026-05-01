package com.example.productbff.service;

import com.example.productbff.dto.request.ProductRequestDto;
import com.example.productbff.dto.response.ProductResponseDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ProductBffService {

    ProductResponseDto getById(Long id);

    List<ProductResponseDto> getAll();

    ProductResponseDto create(ProductRequestDto dto);

    ProductResponseDto update(Long id, ProductRequestDto dto);

    void delete(Long id);

    ProductResponseDto activate(Long id);

    ProductResponseDto deactivate(Long id);

    void uploadPhoto(Long id, MultipartFile file);
}
