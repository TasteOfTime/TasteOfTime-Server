package com.tasteoftime.server.controller;

import com.tasteoftime.server.entity.Unlock;
import com.tasteoftime.server.service.UnlockService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/country")
public class UnlockController
{
    private final UnlockService unlockService;

    public UnlockController(UnlockService unlockService)
    {
        this.unlockService = unlockService;
    }

    @GetMapping("/unlock/{userID}")
    public ResponseEntity<List<Unlock>> GetUnlockList(@PathVariable String userID)
    {
        List<Unlock> unlockList = unlockService.GetUnlockList(userID);

        return ResponseEntity.ok(unlockList);
    }

    @PostMapping("/unlock")
    public ResponseEntity<String> UnlockCountry(@RequestBody Unlock request)
    {
        unlockService.UnlockCountry(request.getUserID(), request.getCountryID());

        return ResponseEntity.ok("국가 해금 완료");
    }
}
