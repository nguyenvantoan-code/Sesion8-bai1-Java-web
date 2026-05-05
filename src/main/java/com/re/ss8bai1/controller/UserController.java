package com.re.ss8bai1.controller;

import com.example.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(
            @Valid @RequestBody AddressDto addressDto
    ) {

        // logic update database

        return ResponseEntity.ok("Cập nhật địa chỉ thành công");
    }
}