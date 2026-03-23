package com.example.common.aspect;

import cn.dev33.satoken.stp.StpUtil;
import com.example.common.BusinessException;
import com.example.common.Constants;
import com.example.common.ResultCode;
import com.example.common.annotation.RepeatSubmit;
import com.example.common.request.PageRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import jakarta.servlet.http.HttpServletRequest;
import java.util.concurrent.TimeUnit;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class RepeatSubmitAspect {

    private final RedisTemplate<String, Object> redisTemplate;

    @Around("@annotation(repeatSubmit)")
    public Object around(ProceedingJoinPoint point, RepeatSubmit repeatSubmit) throws Throwable {
        HttpServletRequest request = getRequest();
        if (request == null) {
            return point.proceed();
        }

        String loginId = StpUtil.getLoginIdAsString();
        String submitKey = Constants.Redis.REPEAT_SUBMIT_KEY + loginId + ":" + request.getRequestURI();

        Boolean isPresent = redisTemplate.opsForValue().get(submitKey) != null;
        if (Boolean.TRUE.equals(isPresent)) {
            throw new BusinessException(ResultCode.REPEAT_SUBMIT, repeatSubmit.message());
        }

        redisTemplate.opsForValue().set(submitKey, "1", repeatSubmit.expireTime(), TimeUnit.MILLISECONDS);

        try {
            return point.proceed();
        } finally {
            redisTemplate.delete(submitKey);
        }
    }

    private HttpServletRequest getRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attributes != null ? attributes.getRequest() : null;
    }
}
