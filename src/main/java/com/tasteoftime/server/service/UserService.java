package com.tasteoftime.server.service;

import com.tasteoftime.server.entity.User;
import com.tasteoftime.server.repository.UserRepository;
import com.tasteoftime.server.response.LoginResponse;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService
{
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository)
    {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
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
    }

    public LoginResponse Login(String userID, String password)
    {
        User user = userRepository.findByUserID(userID).orElseThrow(() -> new IllegalArgumentException("로그인 정보가 일치하지 않습니다."));

        if (!passwordEncoder.matches(password, user.GetPassword()))
        {
            throw new IllegalArgumentException("로그인 정보가 일치하지 않습니다.");
        }

        return new LoginResponse(userID, user.GetNickname());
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
}
