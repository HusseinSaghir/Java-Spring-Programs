package edu.wccnet.hsaghir;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MortgageService {

    // M = P[r(1+r)^n]/[(1+r)^n-1]
    public double calculateMonthlyPayment(double principal, double downPayment, 
                                         double annualInterestRate, int loanTermYears) {
        double P = principal - downPayment;  // Principal loan amount
        double r = annualInterestRate / 12;   // Monthly interest rate
        int n = loanTermYears * 12;           // Total number of payments
        
        // If no interest, just divide loan by number of payments
        if (r == 0) {
            return P / n;
        }
        
        // M = P[r(1+r)^n]/[(1+r)^n-1]
        double powerTerm = Math.pow(1 + r, n);
        double M = P * (r * powerTerm) / (powerTerm - 1);
        
        return M;
    }

    // Generate amortization schedule
    public List<MortgagePayment> generateAmortizationSchedule(double principal, 
                                                              double downPayment,
                                                              double annualInterestRate, 
                                                              int loanTermYears) {
        List<MortgagePayment> schedule = new ArrayList<>();
        
        double OLB = principal - downPayment;  // Outstanding Loan Balance
        double r = annualInterestRate / 12;     // Monthly interest rate
        int n = loanTermYears * 12;             // Total payments
        double TMP = calculateMonthlyPayment(principal, downPayment, annualInterestRate, loanTermYears);
        
        // Loop through each payment
        for (int i = 1; i <= n && OLB > 0; i++) {
            // Principal Payment = TMP - (OLB × Interest Rate / 12 Months)
            double interestPaid = OLB * r;
            double principalPaid = TMP - interestPaid;
            
            // Adjust for final payment
            if (principalPaid > OLB) {
                principalPaid = OLB;
            }
            
            // Update balance
            OLB = OLB - principalPaid;
            if (OLB < 0) OLB = 0;
            
            // Store this payment
            MortgagePayment payment = new MortgagePayment();
            payment.setPaymentNumber(i);
            payment.setPrincipalPaid(CalculatorUtil.round(principalPaid, 2));
            payment.setInterestPaid(CalculatorUtil.round(interestPaid, 2));
            payment.setOutstandingBalance(CalculatorUtil.round(OLB, 2));
            schedule.add(payment);
        }
        
        return schedule;
    }
}