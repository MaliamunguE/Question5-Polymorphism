/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.question5.polymorphism;

/**
 *
 * @author malia
 */
public class CarLoan {
    int id;
    String type;
    double amount;
    String name;
    String carLien;

    // Constructor
    public CarLoan(int id, String type, double amount, String name, String carLien) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.name = name;
        this.carLien = carLien;
    }

    // Display method
    public void displayLoanDetails() {
        System.out.println("Car Loan Details:");
        System.out.println("ID: " + id);
        System.out.println("Type: " + type);
        System.out.println("Amount: $" + amount);
        System.out.println("Name: " + name);
        System.out.println("Car Lien: " + carLien);
        System.out.println("----------------------------");
    }
}
