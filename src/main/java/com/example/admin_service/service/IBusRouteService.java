package com.example.admin_service.service;

import java.util.List;

import com.example.admin_service.dto.BusStopsDto;

public interface IBusRouteService {
    List<String> getBusNumbers();

    BusStopsDto getBusStops(String busNumber);
}
