package com.meliphar.QuanLyKho.security;
import com.meliphar.QuanLyKho.audit.AuditContext;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;
public class UserContextFilter implements Filter{
    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain
    ) throws IOException, ServletException {

        try {
            HttpServletRequest req = (HttpServletRequest) request;
            String userId = req.getHeader("X-USER-ID");

            if (userId != null) {
                Long uid = Long.parseLong(userId);
                UserContext.set(uid);
                AuditContext.setUserId(uid);
            }

            chain.doFilter(request, response);
        } finally {
            UserContext.clear();
            AuditContext.clear();
        }
    }
}
