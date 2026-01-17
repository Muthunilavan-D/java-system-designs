package oops;

import java.util.ArrayList;

import java.util.Scanner;

public class Bank {

    static Scanner s = new Scanner(System.in);
    static ArrayList<BankAccount> accounts = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("-------------BANK SERVER--------------");
            System.out.println("1.Create Account\n2.Login\n3.Exit");
            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(s.nextLine());
            } catch (Exception e) {
                continue;
            }
            switch (choice) {
                case 1 -> {
                    createAccount();
                    break;
                }
                case 2 -> {
                    validateUser();
                    break;
                }
                case 3 -> {
                    return;
                }
            }
        }
    }

    public static void validateUser() {
        int acc_no;
        while (true) {
            System.out.print("\nEnter Account No. (-1 to exit): ");

            try {
                acc_no = Integer.parseInt(s.nextLine());
            } catch (Exception e) {
                continue;
            }
            if (acc_no == -1) {
                return;
            }
            if (acc_no < 0 || acc_no >= accounts.size()) {
                System.out.print("\n❌ Invalid Account Number! Try again.\n");
                continue;
            }
            System.out.print("\nEnter Your Password " + accounts.get(acc_no).getName() + "(type exit for main menu): ");
            String pwd = s.nextLine();
            if (pwd.equalsIgnoreCase("exit")) {
                return;
            }
            if (accounts.get(acc_no).getPassword().equals(pwd)) {
                System.out.print("\nLogin successful " + accounts.get(acc_no).getName());
                break;
            } else {
                System.out.print("\nInvalid Password! Try Again.");
            }
        }
        int choice2;
        while (true) {
            System.out.print("\n1.View Balance\n2.Deposit amount\n3.Withdraw amount\n4.Logout");
            System.out.print("\nEnter your choice: ");
            try {
                choice2 = Integer.parseInt(s.nextLine());
            } catch (Exception e) {
                continue;
            }
            switch (choice2) {
                case 1 -> {
                    accounts.get(acc_no).getbalance();
                    break;
                }
                case 2 -> {
                    System.out.print("\nEnter the amount to deposit: ");
                    int amt;
                    try {
                        amt = Integer.parseInt(s.nextLine());
                    } catch (Exception e) {
                        continue;
                    }
                    accounts.get(acc_no).deposit(amt);
                    break;
                }
                case 3 -> {
                    System.out.print("\nEnter amount to withdraw:");
                    int amt2;
                    try {
                        amt2 = Integer.parseInt(s.nextLine());
                    } catch (Exception e) {
                        continue;
                    }
                    accounts.get(acc_no).withdraw(amt2);
                    break;
                }
                case 4 -> {
                    System.out.print(
                            "\nLogging out....\n");
                    break;
                }
            }
            if (choice2 == 4) {
                break;
            }
        }
    }

    public static void createAccount() {
        while (true) {
            System.out.print("\nEnter Name(should not contain 0-9 or symbols) or (type exit for main menu): ");
            String name = s.nextLine().trim();
            if (name.equalsIgnoreCase("exit")) {
                return;
            }
            if (!name.isEmpty() && name.matches("[a-zA-Z ]+")) {
                System.out.print("\nEnter Password(Must contain alphabets,numbers and symbols): ");
                String pass = s.nextLine();
                if (pass.matches("^(?=.*[A-Za-z])(?=.*\\d)(?=.*\\W).{8,}$")) {
                    System.out.print("\nValid password");
                    accounts.add(new BankAccount(name, pass));
                    System.out.print("\nYOUR ACCOUNT NO.: " + (accounts.size() - 1) + "\n");
                    accounts.get(accounts.size() - 1).setAcc_no(accounts.size() - 1);
                    return;
                } else {
                    System.out.print("\nInvalid password");
                }
            } else {
                System.out.print("\nInvalid username");
            }
        }
    }
}
