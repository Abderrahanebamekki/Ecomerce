package com.example.ecomerce.core.domain.wishing;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class WishingResponse{
   private Long id;
   private String name;
   private Double price;
}
