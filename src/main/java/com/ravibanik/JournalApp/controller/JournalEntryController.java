package com.ravibanik.JournalApp.controller;

import com.ravibanik.JournalApp.entity.JournalEntry;
import com.ravibanik.JournalApp.entity.User;
import com.ravibanik.JournalApp.repository.UserRepo;
import com.ravibanik.JournalApp.service.JournalEntryService;
import com.ravibanik.JournalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

//    private Map<Integer, JournalEntry> entries = new HashMap<>();  // crete a hashmap to store all journal entries

    @Autowired
    private JournalEntryService journalEntryService;


    @GetMapping("/getEntries")
    public ResponseEntity<List<JournalEntry>> getAllEntriesOfUser(){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return new ResponseEntity<>(journalEntryService.getAll(username), HttpStatus.OK);
    }

    @PostMapping("/createEntry")
    public ResponseEntity<?> setEntry(@RequestBody JournalEntry myEntry) {
        try {
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            if (myEntry.getTitle() == null) {
                return new ResponseEntity<>("Title is required", HttpStatus.NOT_ACCEPTABLE);
            }
            if (myEntry.getContent() == null){
                return new ResponseEntity<>("content can't be empty", HttpStatus.NOT_ACCEPTABLE);
            }
            journalEntryService.set(myEntry, username);
            return new ResponseEntity<>(true, HttpStatus.CREATED);
        } catch (Exception e) {
            if (e.getMessage().equals("User not found")) {
                return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_ACCEPTABLE);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<JournalEntry> getEntry(@PathVariable String id) {     //@PathVariable to get the parameter from url
//        return entries.get(id);
//        return journalEntryService.get(id);
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        JournalEntry ent = journalEntryService.get(id, username);
         if (ent == null){
             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
         }
        return new ResponseEntity<>(ent, HttpStatus.OK);
    }


    @DeleteMapping("/id/{id}")
    public ResponseEntity<Boolean> deleteEntry(@PathVariable ObjectId id){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        if (journalEntryService.delete(id,username)){
        return new ResponseEntity<>(true,HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(false,HttpStatus.NOT_FOUND);
    }

    @PutMapping("/id/{id}")
    public ResponseEntity<JournalEntry> updateEntry(@PathVariable ObjectId id, @RequestBody JournalEntry updateEntry){
        // maybe in this something is wrong when u write different id it cretes server error
        JournalEntry e1 = journalEntryService.update(id,updateEntry);
        if (e1 != null){
            return new ResponseEntity<>(e1 , HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}


//JournalEntryController --> JournalEntryService --> JournalEntryRepo
