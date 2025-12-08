package com.spring.smartshop.service.interfaces;

import com.spring.smartshop.dto.request.LoginRequestDTO;
import com.spring.smartshop.entity.User;
import jakarta.servlet.http.HttpSession;

public interface IAuthService {

    User login(LoginRequestDTO request, HttpSession session);
    void logout(HttpSession session);

}
