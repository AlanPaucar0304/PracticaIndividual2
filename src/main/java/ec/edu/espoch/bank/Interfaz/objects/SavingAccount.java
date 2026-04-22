/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.bank.Interfaz.objects;


//herencia
public class SavingAccount extends Account {
// atributo
    protected boolean state;
//constructor
    public SavingAccount(boolean state, float balance, float annualInterest) {
        super(balance, annualInterest);
        this.state = state;
    }

  
    public boolean isState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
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

    public int getNumwithdIDrawals() {
        return numwithDrawals;
    }

    public void setNumwithdIDrawals(int numwithdIDrawals) {
        this.numwithDrawals = numwithdIDrawals;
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

