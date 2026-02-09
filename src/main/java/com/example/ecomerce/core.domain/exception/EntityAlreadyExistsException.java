package com.example.ecomerce.core.domain.exception;


import lombok.Getter;

@Getter
public class EntityAlreadyExistsException extends RuntimeException {
    private final String entityType;
    private final String field;
    private final Object value;

    public EntityAlreadyExistsException (String entityType, String field, Object value) {
        super(String.format("%s with %s '%s' already exists.", entityType, field, value));
        this.entityType = entityType;
        this.field = field;
        this.value = value;
    }
}
