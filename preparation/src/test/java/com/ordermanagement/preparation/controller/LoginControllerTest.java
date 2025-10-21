package com.ordermanagement.preparation.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.ordermanagement.preparation.controller.dto.LoginDto;

@ExtendWith(MockitoExtension.class)
public class LoginControllerTest {
    
    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private LoginController loginController;

    private LoginDto loginDto;

    @BeforeEach
    void setUp() {
        loginDto = new LoginDto("username", "password");
    }

    @Test
    void testLogin() {
        String expectedResponse = "JWT_TOKEN";
        String url = "http://authservice:8080/login";
        ResponseEntity<String> mockResponse = new ResponseEntity<>(expectedResponse, HttpStatus.OK);

        when(restTemplate.postForEntity(eq(url), any(HttpEntity.class), eq(String.class)))
                .thenReturn(mockResponse);

        String result = loginController.login(loginDto);

        assertThat(result).isEqualTo(expectedResponse);
        verify(restTemplate, times(1))
                .postForEntity(eq(url), any(HttpEntity.class), eq(String.class));
        verifyNoMoreInteractions(restTemplate);
    }
}
