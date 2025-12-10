package edu.wccnet.hsaghir;

public class MortgagePayment {
    private int paymentNumber;
    private double principalPaid;
    private double interestPaid;
    private double outstandingBalance;

    public MortgagePayment() {
    }

    public MortgagePayment(int paymentNumber, double principalPaid, 
                          double interestPaid, double outstandingBalance) {
        this.paymentNumber = paymentNumber;
        this.principalPaid = principalPaid;
        this.interestPaid = interestPaid;
        this.outstandingBalance = outstandingBalance;
    }

    // Getters and Setters
    public int getPaymentNumber() {
        return paymentNumber;
    }

    public void setPaymentNumber(int paymentNumber) {
        this.paymentNumber = paymentNumber;
    }

    public double getPrincipalPaid() {
        return principalPaid;
    }

    public void setPrincipalPaid(double principalPaid) {
        this.principalPaid = principalPaid;
    }

    public double getInterestPaid() {
        return interestPaid;
    }

    public void setInterestPaid(double interestPaid) {
        this.interestPaid = interestPaid;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setOutstandingBalance(double outstandingBalance) {
        this.outstandingBalance = outstandingBalance;
    }

    @Override
    public String toString() {
        return "MortgagePayment{" +
                "paymentNumber=" + paymentNumber +
                ", principalPaid=" + principalPaid +
                ", interestPaid=" + interestPaid +
                ", outstandingBalance=" + outstandingBalance +
                '}';
    }
}