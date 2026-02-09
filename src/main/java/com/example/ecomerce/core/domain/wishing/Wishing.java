package com.example.ecomerce.core.domain.wishing;



import com.example.ecomerce.core.domain.product.ProductEntity;
import com.example.ecomerce.core.domain.user.UserEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Wishing {

    private Long id;

    private UserEntity user;

    private ProductEntity product;

    private LocalDateTime createdAt;
}


