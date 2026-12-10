package com.tasteoftime.server.controller;

import com.tasteoftime.server.response.LoginRequest;
import com.tasteoftime.server.response.RegisterRequest;
import com.tasteoftime.server.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/users")
public class UserController
{
    private final UserService userService;

    public UserController(UserService userService)
    {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String Register(@RequestBody RegisterRequest request)
    {
        userService.Register(request.getUserID(), request.getPassword(), request.getNickname(), request.getLatitude(), request.getLongitude());
        return "회원가입이 완료되었습니다.";
    }

    @PostMapping("/login")
    public String Login(@RequestBody LoginRequest request)
    {
        userService.Login(request.getUserID(), request.getPassword());
        return "로그인이 완료되었습니다.";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> HandleException(IllegalArgumentException e)
    {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
}
