package fr.ediciones_eni.jakartaee.jpa.utils;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.interceptor.InterceptorBinding;

@Retention(RetentionPolicy.RUNTIME) 
@Target( { ElementType.TYPE, ElementType.METHOD }) 
@InterceptorBinding 
public @interface Transactional {}

