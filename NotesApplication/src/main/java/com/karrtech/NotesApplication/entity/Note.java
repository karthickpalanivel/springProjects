package com.karrtech.NotesApplication.entity;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.web.ErrorResponse;

import java.time.LocalDateTime;

@Entity
@Table(name = "notes")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String content;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private Boolean status;

    @PrePersist
    public void prePersist(){
        this.createdAt = LocalDateTime.now();
        this.status = false;
    }
}
