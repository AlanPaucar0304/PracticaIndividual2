/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.bank.datasource;

import ec.edu.espoch.bank.Interfaz.objects.Account;

public class Accounts {
    
 // metodos
    public boolean deposit(Account account ,float value) {
        float newBalance = account.getBalance()+ value;
        account.setBalance(newBalance);
        return true;

    }

    public boolean withdraw(float value) {
        return true;
    }

    private float calculatedMonthlyinterest() {
        return 0.0F;
    }

    public boolean statementMonthly() {
        
        return true;
    }

    public void print(Account account) {
        System.out.println("Saldo"+account.getBalance());
        System.out.println("Numero Dposito: "+account.getNumberPosits());
        System.out.println("Numero de Retiros: "+account.getNumwithDrawals());
        System.out.println("Interes Anual:"+account.getAnnualInterest());
        System.out.println("Mensualidad Gratuita: "+account.getMonthlyFree());
     
        

    }
}
