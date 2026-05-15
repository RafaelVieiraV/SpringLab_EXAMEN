package com.repository;

import com.domain.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DeviceRepository extends JpaRepository<Device, Long> {
    Optional<Device> findBySerial(String serial);

    // Filtra automáticamente los que no están eliminados lógicamente
    List<Device> findAllByDeletedFalse();

    // Búsqueda parcial por categoría (Prueba 6)
    List<Device> findByCategoryContainingIgnoreCaseAndDeletedFalse(String category);

    // Bonus: Stock bajo
    List<Device> findByStockLessThanAndDeletedFalse(Integer threshold);
}