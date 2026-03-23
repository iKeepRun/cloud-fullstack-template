package com.example.common.xss;

import cn.hutool.core.util.EscapeUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import org.springframework.util.StringUtils;

public class XssRequestWrapper extends HttpServletRequestWrapper {

    public XssRequestWrapper(HttpServletRequest request) {
        super(request);
    }

    @Override
    public String getParameter(String name) {
        String value = super.getParameter(name);
        return StringUtils.hasText(value) ? escape(value) : value;
    }

    @Override
    public String[] getParameterValues(String name) {
        String[] values = super.getParameterValues(name);
        if (values == null) {
            return null;
        }
        String[] escapedValues = new String[values.length];
        for (int i = 0; i < values.length; i++) {
            escapedValues[i] = StringUtils.hasText(values[i]) ? escape(values[i]) : values[i];
        }
        return escapedValues;
    }

    private String escape(String value) {
        if (value == null) {
            return null;
        }
        String escaped = EscapeUtil.escape(value);
        escaped = escaped.replaceAll("javascript:", "");
        escaped = escaped.replaceAll("on\\w+=", "");
        return escaped;
    }
}
