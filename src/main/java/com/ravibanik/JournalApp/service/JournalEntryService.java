package com.ravibanik.JournalApp.service;

import com.ravibanik.JournalApp.entity.JournalEntry;
import com.ravibanik.JournalApp.entity.User;
import com.ravibanik.JournalApp.repository.JournalEntryRepo;
import com.ravibanik.JournalApp.repository.UserRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@Service
public class JournalEntryService {

    @Autowired
    public JournalEntryRepo jornalEntryRepository;

    @Autowired
    public UserRepo userRepo;

//    @Transactional   // this will work only work when u use MongoDB Atlas
    public void set(JournalEntry entry, String username) throws Exception {
        entry.setDateTime(LocalDateTime.now());
        User u1 = userRepo.findByUserName(username);   // this line find the username
        if (u1 == null) {
            throw new Exception("User not found");
        }
        JournalEntry saved = jornalEntryRepository.save(entry);  //This line saves the journal entry to the database.
        u1.getJournalEntryList().add(saved);     //This line adds the saved journal entry to the user's list of journal entries.
        userRepo.save(u1);      //This line saves the updated User object back to the database.
    }

    public List<JournalEntry> getAll(String username){
        User u1 = userRepo.findByUserName(username);
        return u1.getJournalEntryList();
    }

    public JournalEntry get(String id, String username){
        User u1 = userRepo.findByUserName(username);
        return u1.getJournalEntryList().stream()
                .filter(journalEntry -> journalEntry.getId().equals(id))  //checking the id we got is equal to the id present in the journalentry
                .findFirst()   //if the id is present then it because it returns a collection of journalentry so we use findFirst to get the first element
                .orElse(null);    //if the id is not present then it will return null
    }


    public boolean delete(ObjectId id, String username){
        if (!jornalEntryRepository.findById(id).isPresent()){
            return false;
        }
        User u1 = userRepo.findByUserName(username);
        boolean removed = u1.getJournalEntryList().removeIf(journalEntry -> journalEntry.getId().equals(id.toString()));
        if (removed){
        jornalEntryRepository.deleteById(id);
        userRepo.save(u1);
        return true;
        }
        return false;
    }

    public JournalEntry update(ObjectId id, JournalEntry entry){
        String name = SecurityContextHolder.getContext().getAuthentication().getName();
        User u1 = userRepo.findByUserName(name);
        List<JournalEntry> foundentry = u1.getJournalEntryList().stream().filter(journalEntry -> journalEntry.getId().equals(id.toString())).toList();
        if (!foundentry.isEmpty()){
          JournalEntry old = jornalEntryRepository.findById(id).orElse(null);
          old.setTitle(entry.getTitle()!= null ? entry.getTitle() : old.getTitle() );
          old.setContent(entry.getContent() != null ? entry.getContent() : old.getContent());
          jornalEntryRepository.save(old);
          return old;
        }
        return null;
    }
}
