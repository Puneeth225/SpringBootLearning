package com.springboot.journalApp.service;

import com.springboot.journalApp.entity.Users;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class UserArgumentProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
            return Stream.of(
                    Arguments.of(Users.builder().userName("Sharma").password("Sharma").build()),
                    Arguments.of(Users.builder().userName("Ok").password("secret").build())
            );
        }
}
