package com.example.ecomerce.core.domain.wishing;

import com.example.ecomerce.core.domain.product.ProductEntity;
import com.example.ecomerce.core.domain.user.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface WishingRepository extends JpaRepository<WishingEntity , Long> {

    boolean existsByProductAndUser(ProductEntity product, UserEntity user);
    List<WishingEntity> findAllByUser(UserEntity user);
    WishingEntity findWishingEntityByUserAndProduct(UserEntity user, ProductEntity product);

}
