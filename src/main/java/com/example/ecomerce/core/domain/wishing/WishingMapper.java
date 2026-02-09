package com.example.ecomerce.core.domain.wishing;

public class WishingMapper {

    public static WishingResponse toDto(WishingEntity wishing){
        return WishingResponse.builder()
                .id(wishing.getProduct().getId())
                .name(wishing.getProduct().getName())
                .price(wishing.getProduct().getPrice())
                .build();
    }

}
