/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistempembayaranminimarket;

/**
 *
 * @author lenov
 */
public class CashPayment extends Payment {
    private double cashReceived;

    public CashPayment(double amount, double cashReceived) {
        super(amount);
        this.cashReceived = cashReceived;
    }

    @Override
    public void pay() {   // Method Overriding
        System.out.println("Processing cash payment...");
        System.out.println("Amount: " + amount);
        System.out.println("Cash Received: " + cashReceived);
        System.out.println("Change: " + getChange());
    }

    public double getChange() {
        return cashReceived - amount;
    }
}