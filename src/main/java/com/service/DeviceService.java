package com.service;

import com.domain.Device;
import java.util.List;

public interface DeviceService {
    Device save(Device device);
    List<Device> findAllActive();
    void deleteLogically(Long id);
    List<Device> searchByCategory(String category);
    List<Device> getLowStock();
}