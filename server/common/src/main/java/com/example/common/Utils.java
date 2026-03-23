package com.example.common;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class Utils {

    private static final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

    public static boolean isEmpty(String str) {
        return StrUtil.isBlank(str);
    }

    public static boolean isNotEmpty(String str) {
        return StrUtil.isNotBlank(str);
    }

    public static boolean isEmpty(List<?> list) {
        return CollUtil.isEmpty(list);
    }

    public static boolean isNotEmpty(List<?> list) {
        return CollUtil.isNotEmpty(list);
    }

    public static boolean isEmpty(Object[] array) {
        return array == null || array.length == 0;
    }

    public static boolean isNotEmpty(Object[] array) {
        return array != null && array.length > 0;
    }

    public static String toJson(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            return null;
        }
    }

    public static <T> T fromJson(String json, Class<T> clazz) {
        try {
            return objectMapper.readValue(json, clazz);
        } catch (Exception e) {
            return null;
        }
    }

    public static <T> T fromJson(String json, TypeReference<T> typeRef) {
        try {
            return objectMapper.readValue(json, typeRef);
        } catch (Exception e) {
            return null;
        }
    }

    public static String md5(String text) {
        return SecureUtil.md5(text);
    }

    public static String md5(byte[] data) {
        return SecureUtil.md5(Arrays.toString(data));
    }

    public static String sha256(String text) {
        return SecureUtil.sha256(text);
    }

    public static String join(List<String> list, String separator) {
        if (isEmpty(list)) {
            return "";
        }
        return String.join(separator, list);
    }

    public static String join(Object[] array, String separator) {
        if (isEmpty(array)) {
            return "";
        }
        return String.join(separator, Arrays.stream(array).map(String::valueOf).toArray(String[]::new));
    }

    public static List<String> split(String str, String separator) {
        if (isEmpty(str)) {
            return List.of();
        }
        return Arrays.stream(str.split(separator)).collect(Collectors.toList());
    }

    public static String trim(String str) {
        return str == null ? "" : str.trim();
    }

    public static String defaultIfEmpty(String str, String defaultStr) {
        return isEmpty(str) ? defaultStr : str;
    }

    public static Long parseLong(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof String) {
            try {
                return Long.parseLong((String) obj);
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }

    public static Integer parseInt(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt((String) obj);
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }

    public static boolean isNumeric(String str) {
        if (isEmpty(str)) {
            return false;
        }
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static String substring(String str, int start, int end) {
        if (isEmpty(str)) {
            return str;
        }
        if (start < 0) {
            start = 0;
        }
        if (end > str.length()) {
            end = str.length();
        }
        if (start >= end) {
            return "";
        }
        return str.substring(start, end);
    }
}
