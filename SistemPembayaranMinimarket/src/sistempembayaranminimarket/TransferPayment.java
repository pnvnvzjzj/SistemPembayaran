/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistempembayaranminimarket;

/**
 *
 * @author lenov
 */
public class TransferPayment extends Payment {
    private String bankName;

    public TransferPayment(double amount, String bankName) {
        super(amount);
        this.bankName = bankName;
    }

    @Override
    public void pay() {
        System.out.println("Processing transfer payment via: " + bankName);
        System.out.println("Amount: " + amount);
    }

    public String getBankName() {
        return bankName;
    }
}