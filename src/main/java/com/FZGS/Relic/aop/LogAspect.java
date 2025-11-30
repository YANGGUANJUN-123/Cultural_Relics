// LogAspect.java
package com.FZGS.Relic.aop;

import com.FZGS.Relic.pojo.SystemLog;
import com.FZGS.Relic.service.SystemLogService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
/**
 * 日志切面
 */
@Aspect
@Component
public class LogAspect {

    @Autowired
    private SystemLogService systemLogService;

    @Pointcut("execution(* com.FZGS.Relic.controller.backstage.*.*(..))")
    public void logPointCut() {}
/**
 * 环绕增强
 */
    @Around("logPointCut()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        long beginTime = System.currentTimeMillis();
        // 执行方法
        Object result = point.proceed();
        // 执行时长(毫秒)
        long time = System.currentTimeMillis() - beginTime;
        // 保存日志
        saveLog(point, time);
        return result;
    }
    /**
     * 保存日志
     */
private void saveLog(ProceedingJoinPoint joinPoint, long time) {
    SystemLog systemLog = new SystemLog();

    // 设置方法名
    MethodSignature signature = (MethodSignature) joinPoint.getSignature();
    String className = joinPoint.getTarget().getClass().getName();
    String methodName = signature.getName();
    systemLog.setMethod(className + "." + methodName + "()");

    // 设置参数
    Object[] args = joinPoint.getArgs();
    StringBuilder params = new StringBuilder();
    for (Object arg : args) {
        if (arg != null) {
            params.append(arg.toString()).append(" ");
        }
    }
    systemLog.setParams(params.toString());

    // 设置用户代理和用户名
    ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
    if (attributes != null) {
        HttpServletRequest request = attributes.getRequest();
        String userAgent = request.getHeader("User-Agent");
        if (userAgent != null) {
            systemLog.setUserAgent(userAgent);
        }
    }
    systemLog.setUsername(getUsername());

    // 设置执行时间和默认状态
    systemLog.setTime(time);
    systemLog.setStatus(1); // 默认成功
    systemLog.setLogLevel("INFO"); // 默认INFO级别
    systemLog.setCreateTime(LocalDateTime.now());

    // 保存日志
    if (systemLogService != null) {
        systemLogService.save(systemLog);
    }
}
    /**
     * 获取用户名
     */
    private String getUsername() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.isAuthenticated() &&
                !(authentication instanceof AnonymousAuthenticationToken)) {
                Object principal = authentication.getPrincipal();
                if (principal instanceof UserDetails) {
                    return ((UserDetails) principal).getUsername();
                } else {
                    return principal.toString();
                }
            }
        } catch (Exception e) {
            // ignore
        }
        return "anonymous";
    }
    /**
     * 获取IP地址
     */
    private String getIpAddress(HttpServletRequest request) {
        String ip = request.getHeader("x-forwarded-for");
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
}
