package org.prashant.focuschain.service;

import org.prashant.focuschain.model.Quest;
import org.prashant.focuschain.model.User;
import org.prashant.focuschain.repository.QuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class QuestService {

    @Autowired
    public QuestRepository questRepository;

    public Quest createQuest(String title, LocalDate deadline, User user){
        Quest newQuest = new Quest();
        newQuest.setTitle(title);
        newQuest.setDeadline(deadline);
        newQuest.setUser(user);
        return questRepository.save(newQuest);
    }
    public Optional<Quest> getActiveQuestForUser(User user){
        return questRepository.findByUser(user);
    }
}
