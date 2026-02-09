package com.example.ecomerce.core.domain.wishing;

import com.example.ecomerce.core.domain.product.ProductEntity;
import com.example.ecomerce.core.domain.product.ProductRepository;
import com.example.ecomerce.core.domain.user.UserEntity;
import com.example.ecomerce.core.domain.user.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WishingServiceImpl implements WishingService {


    private final WishingRepository wishingRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;


    private String getCurrentUserEmail() {
        return SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();
    }

    @Transactional
    @Override
    public void createWish(Long productId) {
        UserEntity user = userRepository.findByEmail(getCurrentUserEmail());

        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        boolean exists = wishingRepository.existsByProductAndUser(product, user);
        if (exists) {
            throw new RuntimeException("Product already in wishlist");
        }

        WishingEntity wish = WishingEntity.builder()
                .user(user)
                .product(product)
                .createdAt(LocalDateTime.now())
                .build();

        wishingRepository.save(wish);

    }

    @Override
    public void deleteWish(Long productId) {
        ProductEntity product = productRepository.findById(productId).orElseThrow();
        UserEntity user = userRepository.findByEmail(getCurrentUserEmail());
        WishingEntity wishing = wishingRepository.findWishingEntityByUserAndProduct(user , product);
        wishingRepository.deleteById(wishing.getId());
    }

    @Override
    public List<WishingResponse> getWishList() {
        List<WishingEntity> wishingEntityList =  wishingRepository.findAllByUser(userRepository.findByEmail(getCurrentUserEmail()));
        return wishingEntityList.stream()
                .map(WishingMapper::toDto)
                .collect(Collectors.toList());
    }
}
