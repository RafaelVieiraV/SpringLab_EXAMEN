package com.service.impl;

import com.domain.Device;
import com.repository.DeviceRepository;
import com.service.DeviceService;
import com.web.advice.ConflictException;
import com.web.advice.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DeviceServiceImpl implements DeviceService {

    @Autowired
    private DeviceRepository repository;

    @Override
    public Device save(Device device) {
        // Prueba 1: Serial duplicado
        if (repository.findBySerial(device.getSerial()).isPresent()) {
            throw new ConflictException("El serial ya existe");
        }
        // Prueba 2: Stock negativo
        if (device.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        return repository.save(device);
    }

    @Override
    public List<Device> findAllActive() {
        return repository.findAllByDeletedFalse();
    }

    @Override
    public void deleteLogically(Long id) {
        Device device = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Dispositivo no encontrado"));
        device.setDeleted(true);
        repository.save(device);
    }

    @Override
    public List<Device> searchByCategory(String category) {
        return repository.findByCategoryContainingIgnoreCaseAndDeletedFalse(category);
    }

    @Override
    public List<Device> getLowStock() {
        return repository.findByStockLessThanAndDeletedFalse(5);
    }
}