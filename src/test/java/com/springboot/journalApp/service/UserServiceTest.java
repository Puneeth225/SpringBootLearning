package com.springboot.journalApp.service;

import com.springboot.journalApp.entity.Users;
import com.springboot.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserRepository userRepository;

    @ParameterizedTest
    @ValueSource(strings = {
            "Good",
            "Puneeth",
            "Sharma"
    })
    public void testFindByUserName(String stUser) {
        assertEquals(4, 2+2);
        assertNotNull(userRepository.findByUserName(stUser));
    }

    @Disabled
    @Test
    public void testCheckEmptyJournalEntries(){
        Users user = userRepository.findByUserName("Good");
        assertTrue(!user.getJournalEntries().isEmpty());
    }

    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1, 1, 2",
            "2, 3, 5",
            "3, 5, 8"
    })
    public void test(int a,int b,int expected) {
        assertEquals(expected, a+b);
    }
}
