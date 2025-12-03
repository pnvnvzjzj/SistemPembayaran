/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistempembayaranminimarket;

/**
 *
 * @author lenov
 */
public class EDCPayment extends Payment {
    private String cardNumber;

    public EDCPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay() {
        System.out.println("Processing EDC payment using card: " + cardNumber);
        System.out.println("Amount: " + amount);
    }

    public String getCardNumber() {
        return cardNumber;
    }
}