package com.eniso;
import com.eniso.hello_world.service.CalculatorService;
import static org.junit.Assert.assertEquals;
import org.junit.Test;


public class SubstractionTest {

    CalculatorService service = new CalculatorService();
    @Test
    public void Test() {
        assertEquals("0.0", service.substraction(-2, -2));
        assertEquals("199.0", service.substraction(200, 1));
        assertEquals("201.0", service.substraction(200, -1));
    }



}
