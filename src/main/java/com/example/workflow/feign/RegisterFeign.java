package com.example.workflow.feign;

import com.example.workflow.config.FeignConfig;
import com.example.workflow.dto.register.RegisterRequestDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "register-client", url = "localhost:8081", configuration = FeignConfig.class)
public interface RegisterFeign {
    @PostMapping("register")
    void register (@RequestBody RegisterRequestDto registerRequestDto) ;
}
