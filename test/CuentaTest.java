import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CuentaTest {

    @Test
    void testAlRetirar100EnCuentaCon500ElSaldoEs400() {

        Cuenta c = new Cuenta();
        c.ingresar(500);

        c.retirar(100);

        assertEquals(400.0, c.getSaldo());
    }

    @Test
    void testAlRetirar500EnCuentaCon200ElSaldoSigueSiendo200() {

        Cuenta c = new Cuenta();
        c.ingresar(200);

        c.retirar(500);

        assertEquals(200.0, c.getSaldo());
    }

    @Test
    void testNoSePuedenRetirarCantidadesNegativas() {

        Cuenta c = new Cuenta();
        c.ingresar(500);

        c.retirar(-100);

        assertEquals(500.0, c.getSaldo());
    }

    @Test
    void testAlRetirar100Con45EnCuentaCon500ElSaldoEs399Con55() {

        Cuenta c = new Cuenta();
        c.ingresar(500);

        c.retirar(100.45);

        assertEquals(399.55, c.getSaldo());
    }

    @Test
    void testRetirarMaximo6000() {

        Cuenta c = new Cuenta();
        c.ingresar(4000);
        c.ingresar(3000); // Así conseguimos los 7000 de saldo sin saltarnos el límite de ingreso

        c.retirar(6000);

        assertEquals(1000.0, c.getSaldo());
    }

    @Test
    void testNoSePuedeRetirarMasDe6000() {

        Cuenta c = new Cuenta();
        c.ingresar(4000);
        c.ingresar(3000); // Tenemos 7000

        c.retirar(6000.01);

        assertEquals(7000.0, c.getSaldo());
    }
    @Test
    void testTransferenciaDe100() {
        Cuenta cuenta1 = new Cuenta();
        cuenta1.ingresar(500);

        Cuenta cuenta2 = new Cuenta();
        cuenta2.ingresar(50);

        cuenta1.transferir(cuenta2, 100);

        assertEquals(400.0, cuenta1.getSaldo());
        assertEquals(150.0, cuenta2.getSaldo());
    }
    @Test
    void testNoSePuedenTransferirCantidadesNegativas() {

        Cuenta cuenta1 = new Cuenta();
        cuenta1.ingresar(500);
        Cuenta cuenta2 = new Cuenta();
        cuenta2.ingresar(50);

        cuenta1.transferir(cuenta2, -100);

        assertEquals(500.0, cuenta1.getSaldo());
        assertEquals(50.0, cuenta2.getSaldo());
    }

    @Test
    void testLimiteDeTransferenciaEs3000() {

        Cuenta cuenta1 = new Cuenta();
        cuenta1.ingresar(3500);
        Cuenta cuenta2 = new Cuenta();
        cuenta2.ingresar(50);

        cuenta1.transferir(cuenta2, 3000);

        assertEquals(500.0, cuenta1.getSaldo());
        assertEquals(3050.0, cuenta2.getSaldo());
    }

    @Test
    void testNoSePuedeTransferirMasDe3000() {

        Cuenta cuenta1 = new Cuenta();
        cuenta1.ingresar(3500);
        Cuenta cuenta2 = new Cuenta();
        cuenta2.ingresar(50);

        cuenta1.transferir(cuenta2, 3000.01);

        assertEquals(3500.0, cuenta1.getSaldo());
        assertEquals(50.0, cuenta2.getSaldo());
    }

}