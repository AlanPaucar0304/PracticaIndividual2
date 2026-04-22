/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ec.edu.espoch.bank.daointerface;

/**
 *
 * @author USUARIO
 */
public interface DaoCheckingAccount {

    public boolean deposit(float value);

    public boolean withdraw(float value);

    public boolean statementMonthly();

    public void print();

}
