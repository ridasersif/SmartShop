package com.spring.smartshop.controller;


import com.spring.smartshop.dto.request.LoginRequestDTO;
import com.spring.smartshop.response.SuccessResponse;
import com.spring.smartshop.service.interfaces.IAuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService authService;



    @PostMapping("/login")
    public ResponseEntity<SuccessResponse<Void>> login(
            @RequestBody LoginRequestDTO requestDTO,
            HttpServletRequest httpServletRequest,
            HttpSession session
            ){
        authService.login(requestDTO,session);

        return ResponseEntity.ok(
                SuccessResponse.of(
                        HttpStatus.OK,
                        "Connexion réussie",
                        null,
                        httpServletRequest.getRequestURI()
                )
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<SuccessResponse<Void>> logout(
            HttpServletRequest httpRequest,
            HttpSession session
    ) {
        authService.logout(session);

        return ResponseEntity.ok(
                SuccessResponse.of(
                        HttpStatus.OK,
                        "Déconnexion réussie",
                        null,
                        httpRequest.getRequestURI()
                )
        );
    }
}
