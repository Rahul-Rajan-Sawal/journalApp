package com.projecto.journalApp.service;

import com.projecto.journalApp.entity.User;
import com.projecto.journalApp.repository.UserRepository;
import org.mockito.ArgumentMatcher;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;

import static  org.mockito.Mockito.*;


public class UserDetailsServiceImplTest {

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Mock
    private UserRepository userRepository;

    void loadUserByUsernameTest(){
    //  when(userRepository.findByUserName(ArgumentMatcher.anyString())).thenReturn(User.builder().userName().passwprd("inri"))
       UserDetails user = userDetailsService.loadUserByUsername("Ram1");
    }
}
