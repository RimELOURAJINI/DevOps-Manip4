package com.eniso;
import com.eniso.hello_world.service.CalculatorService;
import static org.junit.Assert.assertEquals;
import org.junit.Test;


public class MultiplicationTest {
    CalculatorService service = new CalculatorService();

    @Test
    public void Test() {
        assertEquals("1.0", service.multiplication(1, 1));
        assertEquals("-200.0", service.multiplication(200, -1));
        assertEquals("0.0", service.multiplication(200, 0));
        assertEquals("200.0", service.multiplication(-200, -1));
    }





}
