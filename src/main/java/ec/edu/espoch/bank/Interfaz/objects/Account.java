/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.bank.Interfaz.objects;


public class Account {
    
    
protected  float balance;
protected int numberPosits = 0;
protected int numwithDrawals = 0;
protected float annualInterest;
protected float monthlyFree = 0;

    public Account(float balance, float annualInterest) {
        this.balance = balance;
        this.annualInterest = annualInterest;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public int getNumberPosits() {
        return numberPosits;
    }

    public void setNumberPosits(int numberPosits) {
        this.numberPosits = numberPosits;
    }

    public int getNumwithDrawals() {
        return numwithDrawals;
    }

    public void setNumwithDrawals(int numwithDrawals) {
        this.numwithDrawals = numwithDrawals;
    }

    public float getAnnualInterest() {
        return annualInterest;
    }

    public void setAnnualInterest(float annualInterest) {
        this.annualInterest = annualInterest;
    }

    public float getMonthlyFree() {
        return monthlyFree;
    }

    public void setMonthlyFree(float monthlyFree) {
        this.monthlyFree = monthlyFree;
    }
    

}
