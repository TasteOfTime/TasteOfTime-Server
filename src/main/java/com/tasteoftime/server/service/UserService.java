package com.tasteoftime.server.service;

import com.tasteoftime.server.entity.User;
import com.tasteoftime.server.repository.UserRepository;
import com.tasteoftime.server.response.LoginResponse;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.tasteoftime.server.service.JwtTokenProvider;

@Service
public class UserService
{
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final UnlockService unlockService;

    public UserService(UserRepository userRepository, JwtTokenProvider jwtTokenProvider, UnlockService unlockService)
    {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.jwtTokenProvider = jwtTokenProvider;
        this.unlockService = unlockService;
    }

    public void Register(String userID, String password, String nickname, double latitude, double longitude)
    {
        if (userRepository.existsByUserID(userID))
        {
            throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
        }

        String encodedPassword = passwordEncoder.encode(password);

        User user = new User(userID, encodedPassword, nickname, latitude, longitude);

        userRepository.save(user);

        unlockService.UnlockCountry(userID, "Korea_01");
    }

    public LoginResponse Login(String userID, String password)
    {
        User user = userRepository.findByUserID(userID).orElseThrow(() -> new IllegalArgumentException("로그인 정보가 일치하지 않습니다."));

        if (!passwordEncoder.matches(password, user.GetPassword()))
        {
            throw new IllegalArgumentException("로그인 정보가 일치하지 않습니다.");
        }

        String token = jwtTokenProvider.GenerateToken(userID);

        return new LoginResponse(userID, user.GetNickname(), token);
    }

    public LoginResponse AutoLogin(String token)
    {
        try
        {
            String userID = jwtTokenProvider.ValidateToken(token);

            User user = userRepository.findByUserID(userID).orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));

            return new LoginResponse(user.GetUserID(), user.GetNickname(), token);
        }
        catch (Exception e)
        {
            throw new IllegalArgumentException("자동 로그인에 실패했습니다.");
        }
    }

    @Transactional
    public void UpdateNickname(String userID, String nickname)
    {
        User user = userRepository.findByUserID(userID).orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

        user.SetNickname(nickname);
    }

    @Transactional
    public void UpdateLocation(String userID, double latitude, double longitude)
    {
        User user = userRepository.findByUserID(userID).orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

        user.SetLatitude(latitude);
        user.SetLongitude(longitude);
    }

    @Transactional(readOnly = true)
    public String GetCookingFood(String userID)
    {
        User user = userRepository.findByUserID(userID).orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

        return user.GetFoodID();
    }

    @Transactional
    public void SaveCookingFood(String userID, String foodID)
    {
        User user = userRepository.findByUserID(userID).orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

        user.SetFoodID(foodID);
    }

    @Transactional
    public void ResetCookingFood(String userID)
    {
        User user = userRepository.findByUserID(userID).orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

        user.SetFoodID(null);
    }

    @Transactional(readOnly = true)
    public String GetProfile(String userID)
    {
        User user = userRepository.findByUserID(userID).orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

        return user.GetProfile();
    }

    @Transactional
    public void UpdateProfile(String userID, String profile)
    {
        User user = userRepository.findByUserID(userID).orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

        user.SetProfile(profile);
    }
}
