
package com.spring.smartshop.security;

import com.spring.smartshop.entity.User;
import com.spring.smartshop.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserContext {

    private final SessionManager sessionManager;
    private final UserRepository userRepository;


    public User getCurrentUser(HttpSession session) {
        Long id = sessionManager.getUserId(session);
        if (id == null) return null;
        return userRepository.findById(id).orElse(null);
    }


    public void checkAdmin(HttpSession session) {
        String role = sessionManager.getUserRole(session);
        if (role == null || !role.equals("ADMIN")) {
            throw new RuntimeException("Accès refusé : Admin uniquement");
        }
    }


    public void checkClient(HttpSession session) {
        String role = sessionManager.getUserRole(session);
        if (role == null || !role.equals("CLIENT")) {
            throw new RuntimeException("Accès refusé : Client uniquement");
        }
    }
}
