/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistempembayaranminimarket;

/**
 *
 * @author lenov
 */
public class Main {
    public static void main(String[] args) {

        // Polimorfisme: satu variabel, banyak objek
        Payment p1 = new CashPayment(50000, 100000);
        Payment p2 = new TransferPayment(75000, "BCA");
        Payment p3 = new EDCPayment(120000, "1234-5678-9999");

        // VMI (Virtual Method Invocation)
        p1.pay();  // menjalankan pay() CashPayment
        p2.pay();  // menjalankan pay() TransferPayment
        p3.pay();  // menjalankan pay() EDCPayment

        System.out.println("\n=== Heterogeneous Collection ===");
        Payment[] payments = { p1, p2, p3 };   // array berisi objek beda jenis

        printDetails(payments);   // Polymorphic argument
    }

    // Polymorphic Argument: menerima tipe Payment tapi bisa seluruh subclass
    public static void processPayment(Payment p) {
        p.pay(); // VMI
    }

    // Heterogeneous Collection + instanceof + Casting
    public static void printDetails(Payment[] arr) {
        for (Payment p : arr) {

            // VMI berjalan
            p.pay();

            // instanceof digunakan untuk identifikasi objek
            if (p instanceof CashPayment) {
                CashPayment c = (CashPayment) p; // Casting
                System.out.println("Change: " + c.getChange());
            }

            if (p instanceof TransferPayment) {
                TransferPayment t = (TransferPayment) p;
                System.out.println("Bank: " + t.getBankName());
            }

            if (p instanceof EDCPayment) {
                EDCPayment e = (EDCPayment) p;
                System.out.println("Card: " + e.getCardNumber());
            }

            System.out.println("------------------------------------");
        }
    }
}