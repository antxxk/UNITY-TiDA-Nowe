package org.example;

public class Main {
    public static void main(String[] args) {
        BankTransfer transfer = new BankTransfer(
                "Jan", "Kowalski", 1500.75,
                "PL12_3456_7890_1234_5678_9012_3456",
                "PL65_4321_0987_6543_2109_8765_4321"
        );

        if (transfer.doWireTransfer()) {
            System.out.println("✅ Przelew zapisany pomyślnie!");
        }


    }
}
