package com.tasteoftime.server.controller;

import java.util.Map;

import com.tasteoftime.server.entity.Location;
import com.tasteoftime.server.service.LocationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/location")
public class LocationController
{
    private final LocationService locationService;

    public LocationController(LocationService locationService)
    {
        this.locationService = locationService;
    }

    @PostMapping("/session")
    public ResponseEntity<?> createSession()
    {
        String token = locationService.createSession();

        return ResponseEntity.ok(Map.of("token", token));
    }

    @PostMapping("/{token}")
    public ResponseEntity<?> receiveLocation(@PathVariable String token, @RequestBody Location location)
    {
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();

        if (!Double.isFinite(latitude) || !Double.isFinite(longitude) || latitude < -90 || latitude > 90 || longitude < -180 || longitude > 180)
        {
            return ResponseEntity.badRequest().build();
        }

        boolean saved = locationService.saveLocation(token, location);

        if (!saved)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok().build();
    }

    @GetMapping("/{token}")
    public ResponseEntity<?> getLocation(@PathVariable String token)
    {
        Location location = locationService.takeLocation(token);

        if (location != null)
        {
            return ResponseEntity.ok(location);
        }

        if (locationService.hasSession(token))
        {
            return ResponseEntity.accepted().build();
        }

        return ResponseEntity.notFound().build();
    }
}