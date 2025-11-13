package com.eniso;
import com.eniso.hello_world.service.CalculatorService;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class DivisionTest {
    CalculatorService service = new CalculatorService();

    @Test
    public void Test() {
        assertEquals("impossible", service.division(1, 0));
        assertEquals("-200.0", service.division(200, -1));
        assertEquals("100.0", service.division(-200, -2));
        assertEquals("200.0", service.division(200, 1));
    }

}
