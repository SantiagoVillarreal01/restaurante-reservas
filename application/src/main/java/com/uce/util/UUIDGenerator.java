package com.uce.util;

import java.util.UUID;

public class UUIDGenerator {

    private UUIDGenerator() {}

    public static String generateUUID() { 
        return java.util.UUID.randomUUID().toString(); 
    } 
    
}
