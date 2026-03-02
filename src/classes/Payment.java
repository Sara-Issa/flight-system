/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes;

/**
 *
 * @author user
 */
public class Payment {

    private String paymentId;
    private String paymentMethod;
    private double amount;
    private String paymentDate;
    private String status;

    public Payment(String paymentId, String paymentMethod, double amount, String paymentDate, String status) {
        this.paymentId = paymentId;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.status = status;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Method to process payment{
    public void processPayment() {
        this.status = "Processed";
        System.out.println("Payment has been processed.");
    }

    // Method to refund payment
    public void refundPayment() {
        this.status = "Refunded";
        System.out.println("Payment has been refunded.");
    }

// Method to get payment details
    public String getPaymentDetails() {
        return this.paymentId + ", amount $"+ this.amount+ ", payment method " + this.paymentMethod + ", paymentStatus " + this.getStatus() +".";
    }

}
