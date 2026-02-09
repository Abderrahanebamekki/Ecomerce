package com.example.ecomerce.core.domain.wishing;

import java.util.List;

public interface WishingService {

    public void createWish(Long productId);
    public void deleteWish(Long id);
    public List<WishingResponse> getWishList();
}
