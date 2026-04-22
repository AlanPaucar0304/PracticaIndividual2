/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.espoch.bank;

import ec.edu.espoch.bank.Interfaz.objects.Account;
import ec.edu.espoch.bank.datasource.Accounts;

public class Bank {
    
    public static void main(String[] args) {
        Accounts accounts = new Accounts();
        Account account = new Account(10, 5);
        accounts.print(account);
    }
}
