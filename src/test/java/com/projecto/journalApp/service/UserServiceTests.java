package com.projecto.journalApp.service;

import com.projecto.journalApp.entity.User;
import com.projecto.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
public class UserServiceTests {

    @Autowired
    UserRepository userRepository;


    @ParameterizedTest
    @ValueSource(strings = {
        "Ram1",
        "Ram",
            "Noob",
        "John",
        "Jesko"
    })
    public void testFindByUserName(String username){

       // assertNotNull(userRepository.findByUserName(username), "Failed For Name : " +username);

        // assertNotNull(userRepository.findByUserName("John"));
       //User user = userRepository.findByUserName(username);
       //assertTrue(user.getJournalEntries().isEmpty());
        //assertTrue(5>3);
    }



    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "2,10,12",
            "5,4,9"
    })
    public void test(int a , int b , int expected){
        assertEquals(expected,a+b);
    }
}
