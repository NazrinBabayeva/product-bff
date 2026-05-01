package com.example.productbff.service.impl;

import com.example.productbff.dto.request.ProductRequestDto;
import com.example.productbff.dto.response.ProductResponseDto;
import com.example.productbff.service.ProductBffService;
import com.example.productbff.service.client.ProductClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductBffServiceImpl implements ProductBffService {

    private final ProductClient client;

    public ProductResponseDto getById(Long id) {
        return client.getById(id);
    }

    public List<ProductResponseDto> getAll() {
        return client.getAll();
    }

    public ProductResponseDto create(ProductRequestDto dto) {
        return client.create(dto);
    }

    public ProductResponseDto update(Long id, ProductRequestDto dto) {
        return client.update(id, dto);
    }

    public void delete(Long id) {
        client.delete(id);
    }

    public ProductResponseDto activate(Long id) {
        return client.activate(id);
    }

    public ProductResponseDto deactivate(Long id) {
        return client.deactivate(id);
    }

    public void uploadPhoto(Long id, MultipartFile file) {
        client.uploadPhoto(id, file);
    }
}
