package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.repository.JournalEntryRepositiory;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService  {

    @Autowired
    private JournalEntryRepositiory journalEntryRepositiory;

    public void saveEntry(JournalEntry journalEntry){
        journalEntryRepositiory.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepositiory.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id){
        return journalEntryRepositiory.findById(id);
    }

    public void deleteById(ObjectId id){
        journalEntryRepositiory.deleteById(id);
    }
}
