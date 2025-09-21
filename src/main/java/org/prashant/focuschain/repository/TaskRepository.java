package org.prashant.focuschain.repository;

import org.prashant.focuschain.model.Task;
import org.prashant.focuschain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    Optional<Task> findByUserAndDateAndSequenceOrder(User user, LocalDate date, int sequenceOrder);

    List<Task> findByUserAndDate(User user, LocalDate date);
}
