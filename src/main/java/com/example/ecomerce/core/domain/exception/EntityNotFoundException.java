package com.example.ecomerce.core.domain.exception;


import lombok.Getter;
import lombok.Setter;

@Getter
public class EntityNotFoundException extends RuntimeException {
    private final String entityType;
    private final Object identifier;
    private final String field ;

    public EntityNotFoundException(String entityType, String field,Object identifier ) {
        super(String.format("%s not found with %s : %s", entityType, field ,identifier));
        this.entityType = entityType;
        this.identifier = identifier;
        this.field = field;
    }

}
