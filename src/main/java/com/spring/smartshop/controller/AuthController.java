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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;




@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService authService;

    @Operation(summary = "Login user", description = "Authenticate user and start a session")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Connexion réussie"),
            @ApiResponse(responseCode = "401", description = "Invalid credentials")
    })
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

    @Operation(summary = "Logout user", description = "Invalidate the current user session")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Déconnexion réussie")
    })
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