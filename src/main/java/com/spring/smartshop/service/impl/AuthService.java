package com.spring.smartshop.service.impl;

import com.spring.smartshop.dto.request.LoginRequestDTO;
import com.spring.smartshop.entity.User;
import com.spring.smartshop.exception.UnauthorizedException;
import com.spring.smartshop.repository.UserRepository;
import com.spring.smartshop.security.SessionManager;
import com.spring.smartshop.service.interfaces.IAuthService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService implements IAuthService {

    private final UserRepository userRepository;
    private final SessionManager sessionManager;

    @Override
    public User login(LoginRequestDTO request, HttpSession session) {
       User user = userRepository.findUserByUsername(request.getUsername())
               .orElseThrow(()-> new UnauthorizedException("Utilisateur introuvable"));
       if(!user.getPassword().equals(request.getPassword())){
           throw new UnauthorizedException("Mot de passe incorrect");
       }
        sessionManager.createSession(session, user.getId(), user.getRole().name());
       return user;

    }

    @Override
    public void logout(HttpSession session) {
        sessionManager.destroySession(session);
    }

}
