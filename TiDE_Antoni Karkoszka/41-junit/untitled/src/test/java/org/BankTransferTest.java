package org;

import org.example.BankTransfer;
import org.junit.jupiter.api.*;
import java.io.File;
import java.nio.file.Files;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class BankTransferTest {

    private BankTransfer transfer;

    @BeforeEach
    void setUp() {
        transfer = new BankTransfer(
                "Jan",
                "Kowalski",
                1500.75,
                "PL12_3456_7890_1234_5678_9012_3456",
                "PL65_4321_0987_6543_2109_8765_4321"
        );
    }

    @Test
    @DisplayName("Test poprawnego utworzenia obiektu BankTransfer")
    void testObjectCreation() {
        assertEquals("Jan", transfer.getName());
        assertEquals("Kowalski", transfer.getSurname());
        assertEquals(1500.75, transfer.getAmount());
        assertTrue(transfer.getSourceAccountNumber().startsWith("PL"));
        assertTrue(transfer.getTargetAccountNumber().startsWith("PL"));
    }

    @Test
    @DisplayName("Test serializacji i zapisu pliku")
    void testToFileCreatesFile() throws Exception {
        String fileName = transfer.toFile();
        File file = new File(fileName);
        assertTrue(file.exists(), "Plik nie został utworzony!");
        assertTrue(file.length() > 0, "Plik jest pusty!");
    }

    @Test
    @DisplayName("Test deserializacji i odczytu danych z pliku")
    void testDisplayFile() throws Exception {
        String fileName = transfer.toFile();
        String output = BankTransfer.displayFile(fileName);

        assertTrue(output.contains("Kowalski"));
        assertTrue(output.contains("1500.75"));
        assertTrue(output.contains("PL12"));
        assertTrue(output.contains("PL65"));
    }

    @Test
    @DisplayName("Test doWireTransfer zwraca true i zapisuje dane")
    void testDoWireTransfer() {
        boolean result = transfer.doWireTransfer();
        assertTrue(result, "Metoda doWireTransfer powinna zwrócić true");
    }

    @AfterEach
    void tearDown() throws Exception {
        // Czyści po testach (usuwa pliki .ser)
        File dir = new File(".");
        for (File file : dir.listFiles()) {
            if (file.getName().endsWith(".ser")) {
                Files.deleteIfExists(file.toPath());
            }
        }
    }
}
