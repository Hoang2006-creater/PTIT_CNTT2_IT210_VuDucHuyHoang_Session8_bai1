package com.re.session08_bai1.controller;

import com.re.session08_bai1.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/adress")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto address) {
        return ResponseEntity.ok("cập nhật địa chỉ thành công");
    }
}
