/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oops;

/**
 *
 * @author Barath muthu
 */
public class BankAccount {

    private int balance, acc_no;
    private String password, name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    BankAccount(String name, String password) {
        this.name = name;
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String pwd) {
        password = pwd;

    }

    public int getAcc_no() {
        return acc_no;
    }

    public void setAcc_no(int no) {
        this.acc_no = no;
    }

    public int getbalance() {
        if (balance > 0) {
            System.out.println("Available Balance: " + balance);
        } else {
            System.out.println("You have zero balance in your account.");
        }
        return balance;
    }

    public void withdraw(int money) {
        System.out.println("Available Balance: " + balance);
        if (balance >= money && money > 0) {
            balance = balance - money;
            System.out.println("Withdraw Successful\nNew balance:" + balance);
        } else {
            System.out.println("Insufficient Balance or Invalid amount!");
        }
    }

    public void deposit(int money) {
        System.out.println("Available Balance: " + balance);
        if (money > 0) {
            balance += money;
            System.out.println("Rs." + money + "Deposited \nNew Balance: " + balance);
        } else {
            System.out.println("Enter valid amount to deposit!");
        }
    }

}
