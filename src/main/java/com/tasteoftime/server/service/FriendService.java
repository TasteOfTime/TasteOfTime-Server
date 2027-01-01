package com.tasteoftime.server.service;

import com.tasteoftime.server.entity.Friend;
import com.tasteoftime.server.entity.User;
import com.tasteoftime.server.repository.FriendRepository;
import com.tasteoftime.server.repository.UserRepository;
import com.tasteoftime.server.response.FriendResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class FriendService
{
    private final FriendRepository friendRepository;
    private final UserRepository userRepository;

    public FriendService(FriendRepository friendRepository, UserRepository userRepository)
    {
        this.friendRepository = friendRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public boolean SendFriendRequest(String userID, String friendID)
    {
        if (userID.equals(friendID))
        {
            return false;
        }

        if (!userRepository.existsByUserID(userID) || !userRepository.existsByUserID(friendID))
        {
            return false;
        }

        if (friendRepository.existsByUserIDAndFriendID(userID, friendID) || friendRepository.existsByUserIDAndFriendID(friendID, userID))
        {
            return false;
        }

        Friend friend = new Friend(userID, friendID);
        friendRepository.save(friend);

        return true;
    }

    @Transactional(readOnly = true)
    public List<FriendResponse> GetSentFriendRequestList(String userID)
    {
        return friendRepository.findByUserIDAndStatus(userID, "PENDING")
                .stream()
                .map(friend -> {
                    User user = userRepository.findByUserID(friend.getFriendID()).orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

                    return new FriendResponse(user.GetUserID(), user.GetNickname(), user.GetProfile());
                })
                .toList();
    }

    @Transactional
    public boolean RespondFriendRequest(String userID, String friendID, boolean accept)
    {
        Friend friend = friendRepository.findByUserIDAndFriendIDAndStatus(friendID, userID, "PENDING").orElse(null);

        if (friend == null)
        {
            return false;
        }

        if (accept)
        {
            friend.setStatus("ACCEPTED");
        }
        else
        {
            friend.setStatus("REJECTED");
        }

        return true;
    }

    @Transactional(readOnly = true)
    public List<FriendResponse> GetFriendList(String userID)
    {
        List<Friend> sentFriends = friendRepository.findByUserIDAndStatus(userID, "ACCEPTED");
        List<Friend> receivedFriends = friendRepository.findByFriendIDAndStatus(userID, "ACCEPTED");
        List<FriendResponse> result = new ArrayList<>();

        for (Friend friend : sentFriends)
        {
            User user = userRepository.findByUserID(friend.getFriendID()).orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

            result.add(new FriendResponse(user.GetUserID(), user.GetNickname(), user.GetProfile()));
        }

        for (Friend friend : receivedFriends)
        {
            User user = userRepository.findByUserID(friend.getUserID()).orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

            result.add(new FriendResponse(user.GetUserID(), user.GetNickname(), user.GetProfile()));
        }

        return result;
    }

    @Transactional(readOnly = true)
    public List<FriendResponse> GetFriendRequestList(String userID)
    {
        return friendRepository.findByFriendIDAndStatus(userID, "PENDING").stream()
                .map(friend -> {
                    User user = userRepository.findByUserID(friend.getUserID()).orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

                    return new FriendResponse(user.GetUserID(), user.GetNickname(), user.GetProfile());
                }).toList();
    }

    @Transactional
    public boolean DeleteFriend(String userID, String friendID)
    {
        Friend friend = friendRepository.findByUserIDAndFriendIDAndStatus(userID, friendID, "ACCEPTED").orElse(null);

        if (friend == null)
        {
            friend = friendRepository.findByUserIDAndFriendIDAndStatus(friendID, userID, "ACCEPTED").orElse(null);
        }

        if (friend == null)
        {
            return false;
        }

        friendRepository.delete(friend);
        return true;
    }
}