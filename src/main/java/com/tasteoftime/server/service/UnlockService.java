package com.tasteoftime.server.service;

import com.tasteoftime.server.entity.Unlock;
import com.tasteoftime.server.repository.UnlockRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UnlockService
{
    private final UnlockRepository unlockRepository;

    public UnlockService(UnlockRepository unlockRepository)
    {
        this.unlockRepository = unlockRepository;
    }

    public void UnlockCountry(String userID, String countryID)
    {
        if (unlockRepository.existsByUserIDAndCountryID(userID, countryID))
        {
            return;
        }

        Unlock unlock = new Unlock(userID, countryID);

        unlockRepository.save(unlock);
    }

    public List<Unlock> GetUnlockList(String userID)
    {
        return unlockRepository.findByUserIDOrderByUnlockUIDAsc(userID);
    }
}
