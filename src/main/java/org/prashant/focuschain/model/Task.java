package org.prashant.focuschain.model;

import jakarta.persistence.*;
// FIX: Add @Getter and @Setter
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private LocalDate date;

    private int sequenceOrder;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public enum TaskStatus {
        LOCKED, ACTIVE, COMPLETED, BACKLOG
    }
}