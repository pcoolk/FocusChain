package org.prashant.focuschain.repository;

import org.prashant.focuschain.model.Quest;
import org.prashant.focuschain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QuestRepository extends JpaRepository<Quest, Long> {

    Optional<Quest> findByUser(User user);

}
