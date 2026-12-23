package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.JournalEntryRepositiory;
import net.engineeringdigest.journalApp.repository.UserRepositiory;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserService {

    @Autowired
    private UserRepositiory userRepositiory;

    public void saveEntry(User user){
        userRepositiory.save(user);
    }

    public List<User> getAll(){
        return userRepositiory.findAll();
    }

    public Optional<User> findById(ObjectId id){
        return userRepositiory.findById(id);
    }

    public void deleteById(ObjectId id){
        userRepositiory.deleteById(id);
    }
    public User findByUsername(String userName){
        return userRepositiory.findByUserName(userName);
    }
}
