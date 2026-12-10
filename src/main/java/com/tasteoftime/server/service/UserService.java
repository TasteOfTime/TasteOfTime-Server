package com.tasteoftime.server.service;

import com.tasteoftime.server.entity.User;
import com.tasteoftime.server.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService
{
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public  UserService(UserRepository userRepository)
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

    public void Login(String userID, String password)
    {
        Optional<User> userOptional = userRepository.findByUserID(userID);

        if (userOptional.isPresent())
        {
            User user = userOptional.get();

            if (!passwordEncoder.matches(password, user.GetPassword()))
            {
                throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
            }
        }
        else
        {
            throw new IllegalArgumentException("존재하지 않는 아이디입니다.");
        }
    }
}
