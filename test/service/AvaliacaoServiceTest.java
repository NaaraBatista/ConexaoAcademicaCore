
package service;
import org.junit.Test;
import static org.junit.Assert.*;
import service.AvaliacaoService;
import dao.AvaliacaoDAO;

public class AvaliacaoServiceTest {

    @Test
    public void testCalcularMediaNotas() {
        AvaliacaoService service = new AvaliacaoService(new AvaliacaoDAO());
        
        double resultado = service.calcularMediaNotas(8, 6);
        
        assertEquals(7.0, resultado, 0.01);
    }
}