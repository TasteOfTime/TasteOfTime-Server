package com.tasteoftime.server.controller;

import com.tasteoftime.server.response.*;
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

    @GetMapping("/cooking/{userID}")
    public ResponseEntity<String> GetCookingFood(@PathVariable String userID)
    {
        String foodID = userService.GetCookingFood(userID);

        return ResponseEntity.ok(foodID);
    }

    @PutMapping("/cooking")
    public ResponseEntity<String> SaveCookingFood(@RequestBody CookingFoodRequest request)
    {
        userService.SaveCookingFood(request.getUserID(), request.getFoodID());

        return ResponseEntity.ok("조리 음식 저장 성공");
    }

    @DeleteMapping("/cooking/{userID}")
    public ResponseEntity<String> ResetCookingFood(@PathVariable String userID)
    {
        userService.ResetCookingFood(userID);

        return ResponseEntity.ok("조리 음식 초기화 성공");
    }

    @GetMapping("/profile/{userID}")
    public ResponseEntity<String> GetProfile(@PathVariable String userID)
    {
        String profile = userService.GetProfile(userID);

        return ResponseEntity.ok(profile);
    }

    @PutMapping("/profile/{userID}")
    public String UpdateProfile(@PathVariable String userID, @RequestParam String profile)
    {
        userService.UpdateProfile(userID, profile);

        return "프로필 수정 성공";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> HandleException(IllegalArgumentException e)
    {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
}
