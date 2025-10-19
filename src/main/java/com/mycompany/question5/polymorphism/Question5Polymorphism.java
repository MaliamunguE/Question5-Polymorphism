/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.question5.polymorphism;

/**
 *
 * @author malia
 */

public class Question5Polymorphism {
    public static void main(String[] args) {
        // Create car loan objects
        CarLoan loan1 = new CarLoan(101, "Personal Car Loan", 3000.00, "Maliamungu Emmanuel", "Lien1");
        CarLoan loan2 = new CarLoan(102, "Commercial Car Loan", 30000.00, "Emmanuel Ade", "Lien2");

        // Display all values
        loan1.displayLoanDetails();
        loan2.displayLoanDetails();
    }
}
