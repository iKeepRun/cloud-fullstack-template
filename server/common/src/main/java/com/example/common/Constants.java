package com.example.common;

public class Constants {

    public static final class Redis {
        public static final String PREFIX = "cloud:template:";
        public static final String USER_TOKEN_KEY = PREFIX + "user:token:";
        public static final String USER_INFO_KEY = PREFIX + "user:info:";
        public static final String REPEAT_SUBMIT_KEY = PREFIX + "repeat:submit:";
        public static final String CAPTCHA_KEY = PREFIX + "captcha:";
        public static final String RATE_LIMIT_KEY = PREFIX + "rate:limit:";

        public static final int TOKEN_EXPIRE_TIME = 7200;
        public static final int USER_INFO_EXPIRE_TIME = 1800;
        public static final int REPEAT_SUBMIT_EXPIRE_TIME = 5;
    }

    public static final class Security {
        public static final String[] WHITELIST = {
            "/auth/login",
            "/auth/register",
            "/auth/captcha",
            "/doc.html",
            "/swagger-ui/**",
            "/v3/api-docs/**",
            "/swagger-resources/**",
            "/webjars/**",
            "/favicon.ico",
            "/actuator/**"
        };
    }

    public static final class File {
        public static final String DEFAULT_BUCKET = "cloud-template";
        public static final long MAX_FILE_SIZE = 10 * 1024 * 1024;
        public static final String[] ALLOWED_EXTENSIONS = {
            "jpg", "jpeg", "png", "gif", "bmp",
            "pdf", "doc", "docx", "xls", "xlsx",
            "ppt", "pptx", "txt", "zip", "rar"
        };
    }

    public static final class Status {
        public static final int DISABLED = 0;
        public static final int NORMAL = 1;
        public static final int DELETED = 1;
        public static final int NOT_DELETED = 0;
    }
}
