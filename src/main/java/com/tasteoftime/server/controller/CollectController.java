package com.tasteoftime.server.controller;

import com.tasteoftime.server.entity.Collect;
import com.tasteoftime.server.response.CollectRequest;
import com.tasteoftime.server.service.CollectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/collect")
public class CollectController
{
    private final CollectService collectService;

    public CollectController(CollectService collectService)
    {
        this.collectService = collectService;
    }

    @PostMapping
    public ResponseEntity<String> SaveCollect(@RequestBody CollectRequest request)
    {
        boolean result = collectService.SaveCollect(request.getUserID(), request.getFoodID(), request.getNextCountryID());

        if (!result)
        {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("이미 수집한 음식입니다.");
        }

        return ResponseEntity.ok("음식 수집 완료");
    }

    @GetMapping("/{userID}")
    public ResponseEntity<List<Collect>> GetCollectList(@PathVariable String userID)
    {
        List<Collect> collectList = collectService.GetCollectList(userID);

        return ResponseEntity.ok(collectList);
    }

    @GetMapping("/check")
    public ResponseEntity<Boolean> CheckCollect(@RequestParam String userID, @RequestParam String foodID)
    {
        boolean result = collectService.CheckCollect(userID, foodID);
        return ResponseEntity.ok(result);
    }
}
