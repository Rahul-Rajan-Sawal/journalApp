package com.projecto.journalApp.service;

import com.projecto.journalApp.entity.User;
import com.projecto.journalApp.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Slf4j
public class UserService
{
    @Autowired
    private UserRepository userRepository;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

   // private final Logger logger = LoggerFactory.getLogger(UserService.class);





    public boolean saveNewUser(User user){
      try{
          user.setPassword(passwordEncoder.encode(user.getPassword()));
          user.setRoles(Arrays.asList("User"));
          userRepository.save(user);
          return true;
      }catch (Exception e){
          log.error("Error Occoured for");
          log.info("Nooooooooooooob");
          log.warn("Nooooooooooooob");
          log.debug("Nooooooooooooob");
          log.trace("Nooooooooooooob");
          return false;
      }
    }

    public void saveAdmin(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("User","ADMIN"));
        userRepository.save(user);
    }

    public void saveUser(User user){
        userRepository.save(user);
    }

    public List<User> getAll(){
        return userRepository.findAll();
    }

    public Optional<User> findById(ObjectId id){
        return userRepository.findById(id);
    }

    public void DeleteById(ObjectId id){
        userRepository.deleteById(id);
    }

    public User findByUserName(String userName){
        return  userRepository.findByUserName(userName);
    }
}
