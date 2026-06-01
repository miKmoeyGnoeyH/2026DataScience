package com.example.datamesh.auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private static final String HEADER_ROLE = "X-Requester-Role";
    private static final String HEADER_PURPOSE = "X-Purpose";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String roleStr = request.getHeader(HEADER_ROLE);
        String purposeStr = request.getHeader(HEADER_PURPOSE);

        Role role = Role.fromHeader(roleStr);
        Purpose purpose = Purpose.fromHeader(purposeStr);

        if (role == null) {
            response.sendError(HttpStatus.FORBIDDEN.value(), "Missing or invalid X-Requester-Role. Valid values: internal, researcher, commercial, admin");
            return false;
        }
        if (purpose == null) {
            response.sendError(HttpStatus.FORBIDDEN.value(), "Missing or invalid X-Purpose. Valid values: treatment, research, commercial, audit");
            return false;
        }

        request.setAttribute("requesterRole", role);
        request.setAttribute("requesterPurpose", purpose);
        return true;
    }
}
