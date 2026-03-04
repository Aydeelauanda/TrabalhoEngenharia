import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContaBancariaTest {

    @Test
    void deveDepositarValorValido() {

        // Arrange
        ContaBancaria conta = new ContaBancaria();

        // Act
        conta.depositar(100);

        // Assert
        assertEquals(100, conta.consultarSaldo());
    }

    @Test
    void naoDevePermitirDepositoInvalido() {

        // Arrange
        ContaBancaria conta = new ContaBancaria();

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> {
            conta.depositar(0);
        });
    }

    @Test
    void deveSacarValorValido() {

        // Arrange
        ContaBancaria conta = new ContaBancaria();
        conta.depositar(200);

        // Act
        conta.sacar(50);

        // Assert
        assertEquals(150, conta.consultarSaldo());
    }

    @Test
    void naoDevePermitirSaqueMaiorQueSaldo() {

        // Arrange
        ContaBancaria conta = new ContaBancaria();
        conta.depositar(100);

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> {
            conta.sacar(200);
        });
    }

    @Test
    void deveRealizarMultiplasOperacoes() {

        // Arrange
        ContaBancaria conta = new ContaBancaria();

        // Act
        conta.depositar(300);
        conta.sacar(100);
        conta.depositar(50);

        // Assert
        assertEquals(250, conta.consultarSaldo());
    }
}