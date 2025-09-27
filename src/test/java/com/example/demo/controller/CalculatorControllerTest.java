package com.example.demo.controller;

import com.example.demo.service.CalculatorService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
class CalculatorControllerTest {

    @Mock
    private CalculatorService calculatorService;

    @InjectMocks
    private CalculatorController calculatorController;

    @Test
    void testAddWithMock() {
        when(calculatorService.add(2, 3)).thenReturn(10); // подменили результат

        int result = calculatorController.add(2, 3);

        assertThat(result).isEqualTo(10);
        verify(calculatorService, times(1)).add(2, 3);
    }

    @Test
    void testMultiplyWithArgumentCaptor() {
        ArgumentCaptor<Integer> captorA = ArgumentCaptor.forClass(Integer.class);
        ArgumentCaptor<Integer> captorB = ArgumentCaptor.forClass(Integer.class);

        when(calculatorService.multiply(anyInt(), anyInt())).thenReturn(20);

        int result = calculatorController.multiply(4, 5);

        assertThat(result).isEqualTo(20);

        verify(calculatorService).multiply(captorA.capture(), captorB.capture());
        assertThat(captorA.getValue()).isEqualTo(4);
        assertThat(captorB.getValue()).isEqualTo(5);
    }
}
