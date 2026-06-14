package com.disasterrelief.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="incidents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Incident {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String location;
    private String disasterType;
    private String severity;
    private String status;
    private String description;
}
