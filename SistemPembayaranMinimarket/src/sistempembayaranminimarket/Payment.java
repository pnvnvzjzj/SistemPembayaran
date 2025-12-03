/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistempembayaranminimarket;

/**
 *
 * @author lenov
 */
public class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public void pay() {
        System.out.println("Processing generic payment...");
    }

    public double getAmount() {
        return amount;
    }
}