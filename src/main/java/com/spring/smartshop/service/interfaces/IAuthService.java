package com.spring.smartshop.service.interfaces;

import com.spring.smartshop.dto.request.LoginRequestDTO;
import com.spring.smartshop.entity.User;

public interface IAuthService {

    User login(LoginRequestDTO request);
    void logout();
    User getCurrentUser();

}
