package com.example.ecomerce.application.controller;


import com.example.ecomerce.core.domain.wishing.WishingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/v1/wishing")
@RequiredArgsConstructor
public class WishingProductController {

    private final WishingService wishingService;

    @PostMapping("/{productId}")
    public ResponseEntity<?> addProductToWishing(
            @PathVariable Long productId
    ) {
        wishingService.createWish(productId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }



    @DeleteMapping("/{productId}")
    public ResponseEntity<?> removeProductFromWishing(
            @PathVariable Long productId
    ) {
        wishingService.deleteWish(productId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/")
    public ResponseEntity<?> getMyWishingList() {
        System.out.println(wishingService.getWishList());
        return ResponseEntity.ok(
                wishingService.getWishList()
        );
    }
}

