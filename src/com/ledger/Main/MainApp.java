package com.ledger.Main;

import java.util.Scanner;

import com.ledger.model.User;
import com.ledger.service.AuthService;
import com.ledger.service.LedgerService;

import ServiceImpl.AuthServiceImpl;
import ServiceImpl.LedgerServiceImpl;

public class MainApp {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthServiceImpl();
        LedgerService ledger = new LedgerServiceImpl();

        while (true) {
            System.out.println("1 Register Owner");
            System.out.println("2 Owner Login");
            System.out.println("3 Customer Login");
            System.out.println("4 Exit");

            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Name: ");
                sc.nextLine();
                String n = sc.nextLine();
                System.out.print("Mobile: ");
                String m = sc.next();
                auth.registerOwner(n, m);
            }

            if (ch == 2) {
                System.out.print("Mobile: ");
                String m = sc.next();
                User u = auth.login(m);

                if (u != null && u.getRole().equals("OWNER")) {
                    while (true) {
                        System.out.println("1 New Customer");
                        System.out.println("2 Old Customer");
                        System.out.println("3 Logout");
                        int c = sc.nextInt();

                        if (c == 1) {
                            System.out.print("Customer Name: ");
                            sc.nextLine();
                            String cn = sc.nextLine();
                            System.out.print("Customer Mobile: ");
                            String cm = sc.next();
                            ledger.addCustomer(m, cn, cm);
                        }

                        if (c == 2) {
                            System.out.print("Customer Mobile: ");
                            String cm = sc.next();
                            System.out.println("1 Add Expense");
                            System.out.println("2 View Ledger");
                            int o = sc.nextInt();

                            if (o == 1) {
                                System.out.print("Item: ");
                                sc.nextLine();
                                String d = sc.nextLine();
                                System.out.print("Amount: ");
                                double a = sc.nextDouble();
                                ledger.addExpense(cm, d, a);
                            } else {
                                ledger.viewLedger(cm);
                            }
                        }

                        if (c == 3) break;
                    }
                }
            }

            if (ch == 3) {
                System.out.print("Customer Mobile: ");
                String cm = sc.next();
                ledger.viewLedger(cm);
            }

            if (ch == 4) break;
        }
    }
}
