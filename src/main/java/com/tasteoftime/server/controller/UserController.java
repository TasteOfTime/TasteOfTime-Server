package com.tasteoftime.server.controller;

import com.tasteoftime.server.entity.User;
import com.tasteoftime.server.response.AutoLoginRequest;
import com.tasteoftime.server.response.LoginRequest;
import com.tasteoftime.server.response.LoginResponse;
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
    public LoginResponse Login(@RequestBody LoginRequest request)
    {
        return userService.Login(request.getUserID(), request.getPassword());
    }

    @PostMapping("/auto-login")
    public LoginResponse AutoLogin(@RequestBody AutoLoginRequest request)
    {
        return userService.AutoLogin(request.getToken());
    }

    @PutMapping("/{userID}")
    public String UpdateNickname(@PathVariable String userID, @RequestParam String nickname)
    {
        userService.UpdateNickname(userID, nickname);

        return "닉네임 수정 성공";
    }

    @PutMapping("/{userID}/location")
    public String UpdateLocation(@PathVariable String userID, @RequestParam double latitude, @RequestParam double longitude)
    {
        userService.UpdateLocation(userID, latitude, longitude);

        return "위치 수정 성공";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> HandleException(IllegalArgumentException e)
    {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
}
