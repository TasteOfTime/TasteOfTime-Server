package com.tasteoftime.server.service;

import com.tasteoftime.server.entity.Location;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;


@Service
public class LocationService
{
    private static final long EXPIRE_TIME = 120_000;
    private final ConcurrentHashMap<String, LocationSession> sessions = new ConcurrentHashMap<>();

    public String createSession()
    {
        cleanupExpiredSessions();

        String token = UUID.randomUUID().toString();

        sessions.put(token, new LocationSession());

        return token;
    }

    public boolean saveLocation(String token, Location location)
    {
        LocationSession session = sessions.get(token);

        if (session == null)
        {
            return false;
        }

        synchronized (session)
        {
            if (session.isExpired())
            {
                sessions.remove(token, session);
                return false;
            }

            session.location = location;

            return true;
        }
    }

    public Location takeLocation(String token)
    {
        LocationSession session = sessions.get(token);

        if (session == null)
        {
            return null;
        }

        synchronized (session)
        {
            if (session.isExpired())
            {
                sessions.remove(token, session);
                return null;
            }

            if (session.location == null)
            {
                return null;
            }

            Location location = session.location;

            sessions.remove(token, session);

            return location;
        }
    }

    public boolean hasSession(String token)
    {
        LocationSession session = sessions.get(token);

        if (session == null)
        {
            return false;
        }

        if (session.isExpired())
        {
            sessions.remove(token, session);
            return false;
        }

        return true;
    }

    @Scheduled(fixedRate = 60000)
    public void cleanupExpiredSessions()
    {
        sessions.entrySet().removeIf(entry -> entry.getValue().isExpired());
    }

    private static class LocationSession
    {
        private final long createdAt = System.currentTimeMillis();

        private volatile Location location;

        private boolean isExpired()
        {
            return System.currentTimeMillis() - createdAt > EXPIRE_TIME;
        }
    }
}
