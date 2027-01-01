package com.tasteoftime.server.controller;

import com.tasteoftime.server.response.FriendResponse;
import com.tasteoftime.server.service.FriendService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/friend")
public class FriendController
{
    private final FriendService friendService;

    public FriendController(FriendService friendService)
    {
        this.friendService = friendService;
    }

    @GetMapping("/search")
    public ResponseEntity<List<FriendResponse>> SearchUser(@RequestParam String nickname)
    {
        List<FriendResponse> result = friendService.SearchUser(nickname);

        return ResponseEntity.ok(result);
    }

    @PostMapping("/request")
    public ResponseEntity<String> SendFriendRequest(@RequestParam String userID, @RequestParam String friendID)
    {
        boolean result = friendService.SendFriendRequest(userID, friendID);

        if (!result)
        {
            return ResponseEntity.status(409).body("친구 신청에 실패했습니다.");
        }

        return ResponseEntity.ok("친구 신청 완료");
    }

    @GetMapping("/requests/{userID}")
    public ResponseEntity<List<FriendResponse>> GetFriendRequestList(@PathVariable String userID)
    {
        List<FriendResponse> result = friendService.GetFriendRequestList(userID);

        return ResponseEntity.ok(result);
    }

    @PostMapping("/respond")
    public ResponseEntity<String> RespondFriendRequest(@RequestParam String userID, @RequestParam String friendID, @RequestParam boolean accept)
    {
        boolean result = friendService.RespondFriendRequest(userID, friendID, accept);

        if (!result)
        {
            return ResponseEntity.status(404).body("친구 요청을 찾을 수 없습니다.");
        }

        return ResponseEntity.ok(accept ? "친구 신청 수락 완료" : "친구 신청 거절 완료");
    }

    @GetMapping("/list/{userID}")
    public ResponseEntity<List<FriendResponse>> GetFriendList(@PathVariable String userID)
    {
        List<FriendResponse> result = friendService.GetFriendList(userID);

        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> DeleteFriend(@RequestParam String userID, @RequestParam String friendID)
    {
        boolean result = friendService.DeleteFriend(userID, friendID);

        if (!result)
        {
            return ResponseEntity.status(404).body("친구를 찾을 수 없습니다.");
        }

        return ResponseEntity.ok("친구 삭제 완료");
    }
}