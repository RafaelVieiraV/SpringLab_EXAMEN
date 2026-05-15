package com.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "devices")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String serial;

    private String category;

    private Integer stock;

    @Builder.Default
    private boolean available = true;

    @Builder.Default
    private boolean deleted = false;
}