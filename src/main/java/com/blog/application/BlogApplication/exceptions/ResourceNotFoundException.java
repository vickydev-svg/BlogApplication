package com.blog.application.BlogApplication.exceptions;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceNotFoundException extends RuntimeException {


    String resourceName;
    String fieldName;
    int fieldVale;

    public ResourceNotFoundException(String resourceName, String fieldName, Integer fieldVale) {
        super(String.format("%s not found with %s : %d",resourceName,fieldName,fieldVale));
        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.fieldVale = fieldVale;
    }
}
