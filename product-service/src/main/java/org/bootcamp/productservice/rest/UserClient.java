package org.bootcamp.productservice.rest;

import org.bootcamp.productservice.dto.response.BaseResponse;
import org.bootcamp.productservice.dto.response.ResUserDetailDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service", path = "/user-service")
public interface UserClient {
    @GetMapping("/api/users/{id}")
    BaseResponse<ResUserDetailDto> getDetailUser(
            @PathVariable Long id
    );
}
