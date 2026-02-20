package com.ip404;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class CustomLoginSuccessHandler implements AuthenticationSuccessHandler {

    private final LoginAuditRepository loginAuditRepository;

    public CustomLoginSuccessHandler(LoginAuditRepository repo) {
        this.loginAuditRepository = repo;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        LoginAudit audit = new LoginAudit();
        audit.setUsername(authentication.getName());
        audit.setIpAddress(request.getRemoteAddr());
        audit.setStatus("SUCCESS");

        loginAuditRepository.save(audit);

        response.sendRedirect("/home");
    }
}