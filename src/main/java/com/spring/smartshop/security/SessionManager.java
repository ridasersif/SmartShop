package com.spring.smartshop.security;


import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

@Component
public class SessionManager {

    public static final String USER_ID = "USER_ID";
    public static final String USER_ROLE = "USER_ROLE";

    public void createSession(HttpSession session, Long userId, String role){
        session.setAttribute(USER_ID, userId);
        session.setAttribute(USER_ROLE, role);
    }

    public void destroySession(HttpSession session){
        session.invalidate();
    }

    public Long getUserId(HttpSession session){
        return (Long) session.getAttribute(USER_ID);
    }

    public String getUserRole(HttpSession session){
        return (String) session.getAttribute(USER_ROLE);
    }

    public boolean isLoggedIn(HttpSession session) {
        return session != null && session.getAttribute(USER_ID) != null;
    }

}
