package org.example;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BankTransfer implements Serializable {
    private String name;
    private String surname;
    private double amount;
    private String sourceAccountNumber;
    private String targetAccountNumber;
    private LocalDateTime dateTime;

    public BankTransfer(String name, String surname, double amount,
                        String sourceAccountNumber, String targetAccountNumber) {
        this.name = name;
        this.surname = surname;
        this.amount = amount;
        this.sourceAccountNumber = sourceAccountNumber;
        this.targetAccountNumber = targetAccountNumber;
        this.dateTime = LocalDateTime.now();
    }

    public boolean doWireTransfer() {
        try {
            toFile();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String toFile() throws IOException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String fileName = surname + "_" + dateTime.format(formatter) + ".ser";

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this);
        }
        return fileName;
    }

    public static String displayFile(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            BankTransfer transfer = (BankTransfer) ois.readObject();
            return transfer.toString();
        }
    }

    @Override
    public String toString() {
        return "Przelew [" +
                "Imię='" + name + '\'' +
                ", Nazwisko='" + surname + '\'' +
                ", Kwota=" + amount +
                ", Z konta='" + sourceAccountNumber + '\'' +
                ", Na konto='" + targetAccountNumber + '\'' +
                ", Data=" + dateTime +
                ']';
    }
    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public double getAmount() {
        return amount;
    }

    public String getSourceAccountNumber() {
        return sourceAccountNumber;
    }

    public String getTargetAccountNumber() {
        return targetAccountNumber;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

}

