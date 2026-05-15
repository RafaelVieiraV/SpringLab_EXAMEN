package com; // <--- Cambiado para coincidir con tu estructura real

import com.domain.Device;
import com.repository.DeviceRepository;
import com.service.DeviceService;
import com.web.advice.ConflictException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DeviceServiceTest {

    @Autowired
    private DeviceService deviceService;

    @Autowired
    private DeviceRepository repository;

    @BeforeEach
    void setup() {
        repository.deleteAll();
    }

    @Test
    @DisplayName("Prueba 1 — Evitar serial duplicado")
    void testDuplicateSerial() {
        Device d1 = Device.builder().name("D1").serial("ABC-001").category("C").stock(1).build();
        deviceService.save(d1);

        Device d2 = Device.builder().name("D2").serial("ABC-001").category("C").stock(1).build();
        assertThrows(ConflictException.class, () -> deviceService.save(d2));
    }

    @Test
    @DisplayName("Prueba 2 — No permitir stock negativo")
    void testNegativeStock() {
        Device d = Device.builder().name("D").serial("S1").category("C").stock(-5).build();
        assertThrows(IllegalArgumentException.class, () -> deviceService.save(d));
    }

    @Test
    @DisplayName("Prueba 3 — Desactivar dispositivo")
    void testDeactivate() {
        Device d = deviceService.save(Device.builder().name("L").serial("S").category("C").stock(1).available(true).build());
        d.setAvailable(false);
        Device updated = repository.save(d);

        assertFalse(updated.isAvailable());
        assertEquals("L", updated.getName());
        assertEquals("S", updated.getSerial());
    }

    @Test
    @DisplayName("Prueba 4 — Estadísticas")
    void testStats() {
        deviceService.save(Device.builder().name("A1").serial("S1").category("C").stock(1).available(true).build());
        deviceService.save(Device.builder().name("A2").serial("S2").category("C").stock(1).available(true).build());
        deviceService.save(Device.builder().name("NA").serial("S3").category("C").stock(1).available(false).build());

        List<Device> all = repository.findAll();
        long available = all.stream().filter(Device::isAvailable).count();

        assertEquals(3, all.size());
        assertEquals(2, available);
        assertEquals(1, 3 - available);
    }

    @Test
    @DisplayName("Prueba 5 — Eliminación lógica")
    void testLogicalDelete() {
        Device d = deviceService.save(Device.builder().name("D").serial("S").category("C").stock(1).build());
        deviceService.deleteLogically(d.getId());

        assertTrue(repository.findById(d.getId()).get().isDeleted());
        assertTrue(deviceService.findAllActive().isEmpty());
    }

    @Test
    @DisplayName("Prueba 6 — Búsqueda parcial")
    void testPartialSearch() {
        deviceService.save(Device.builder().name("L1").serial("S1").category("Laptop").stock(1).build());
        deviceService.save(Device.builder().name("L2").serial("S2").category("Laptop Gamer").stock(1).build());
        deviceService.save(Device.builder().name("R1").serial("S3").category("Router").stock(1).build());

        List<Device> results = deviceService.searchByCategory("lap");
        assertEquals(2, results.size());
    }
}