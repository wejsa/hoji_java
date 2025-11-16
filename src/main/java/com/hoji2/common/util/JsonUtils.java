package com.hoji2.common.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

/**
 * JSON 유틸리티
 */
@Slf4j
public class JsonUtils {

    private static ObjectMapper objectMapper;

    private JsonUtils() {
        // Utility class
    }

    /**
     * ObjectMapper 설정
     * Spring Context에서 설정된 ObjectMapper를 사용하기 위함
     */
    public static void setObjectMapper(ObjectMapper mapper) {
        objectMapper = mapper;
    }

    /**
     * ObjectMapper 조회
     */
    private static ObjectMapper getObjectMapper() {
        if (objectMapper == null) {
            objectMapper = new ObjectMapper();
        }
        return objectMapper;
    }

    /**
     * 객체를 JSON 문자열로 변환
     */
    public static String toJson(Object object) {
        try {
            return getObjectMapper().writeValueAsString(object);
        } catch (JsonProcessingException e) {
            log.error("Failed to convert object to JSON", e);
            return null;
        }
    }

    /**
     * 객체를 Pretty JSON 문자열로 변환
     */
    public static String toPrettyJson(Object object) {
        try {
            return getObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(object);
        } catch (JsonProcessingException e) {
            log.error("Failed to convert object to pretty JSON", e);
            return null;
        }
    }

    /**
     * JSON 문자열을 객체로 변환
     */
    public static <T> T fromJson(String json, Class<T> clazz) {
        try {
            return getObjectMapper().readValue(json, clazz);
        } catch (IOException e) {
            log.error("Failed to convert JSON to object", e);
            return null;
        }
    }

    /**
     * JSON 문자열을 객체로 변환 (제네릭 타입)
     */
    public static <T> T fromJson(String json, TypeReference<T> typeReference) {
        try {
            return getObjectMapper().readValue(json, typeReference);
        } catch (IOException e) {
            log.error("Failed to convert JSON to object", e);
            return null;
        }
    }

    /**
     * 객체를 다른 타입의 객체로 변환 (JSON을 거쳐서)
     */
    public static <T> T convertValue(Object object, Class<T> clazz) {
        try {
            return getObjectMapper().convertValue(object, clazz);
        } catch (IllegalArgumentException e) {
            log.error("Failed to convert value", e);
            return null;
        }
    }

    /**
     * 객체를 다른 타입의 객체로 변환 (제네릭 타입)
     */
    public static <T> T convertValue(Object object, TypeReference<T> typeReference) {
        try {
            return getObjectMapper().convertValue(object, typeReference);
        } catch (IllegalArgumentException e) {
            log.error("Failed to convert value", e);
            return null;
        }
    }

    /**
     * JSON 문자열 유효성 검사
     */
    public static boolean isValidJson(String json) {
        if (json == null || json.isEmpty()) {
            return false;
        }
        try {
            getObjectMapper().readTree(json);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
