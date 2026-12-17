package com.tasteoftime.server.service;

import com.tasteoftime.server.entity.Collect;
import com.tasteoftime.server.repository.CollectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CollectService
{
    private final CollectRepository collectRepository;

    public CollectService(CollectRepository collectRepository)
    {
        this.collectRepository = collectRepository;
    }

    @Transactional
    public boolean SaveCollect(String userID, String foodID)
    {
        if (collectRepository.existsByUserIDAndFoodID(userID, foodID))
        {
            return false;
        }

        Collect collect = new Collect(userID, foodID);
        collectRepository.save(collect);

        return true;
    }

    public List<Collect> GetCollectList(String userID)
    {
        return collectRepository.findByUserID(userID);
    }

    public boolean CheckCollect(String userID, String foodID)
    {
        return collectRepository.existsByUserIDAndFoodID(userID, foodID);
    }
}
