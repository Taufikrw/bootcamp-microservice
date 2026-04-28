package org.bootcamp.productservice.controllers;

import lombok.RequiredArgsConstructor;
import org.bootcamp.productservice.dto.response.BaseResponse;
import org.bootcamp.productservice.dto.response.ResPokemonCardDto;
import org.bootcamp.productservice.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/sync")
    public ResponseEntity<BaseResponse<Object>> syncData() {
        productService.syncDataByThirdPartyApi();
        return ResponseEntity.ok(BaseResponse.success("Success", null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<ResPokemonCardDto>> getUserById(
            @PathVariable String id
    ) {
        ResPokemonCardDto pokemon = productService.getPokemonById(id);
        BaseResponse<ResPokemonCardDto> response = BaseResponse.success("Success Get Pokemon", pokemon);
        return ResponseEntity.ok(response);
    }
}
