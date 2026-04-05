/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PlantsNursery;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class MainClass {

    private static PrintWriter outputReservation;
    public static ArrayList< PurchaseOrder> allOrderss = new ArrayList<>();

    static PurchaseOrder Order;

    public static void main() {

        try {

            FileWriter fileWriter = new FileWriter("orders.txt", true); //Set true for append mode

            outputReservation = new PrintWriter(fileWriter);
        } catch (FileNotFoundException ex) {
            System.out.println("Error output file orders");
        } catch (IOException ex) {
            System.out.println("Error output file orders");
        }

        Scanner input;

        File inreservations = new File("orders.txt");

        try {
            input = new Scanner(inreservations);

            while (input.hasNext()) {

                String Fn = input.next();
                String Ln = input.next();
                String Phone = input.next();

                String email = input.next();
                int age = input.nextInt();
                boolean Gift = input.nextBoolean();

                String pName = input.next();
                boolean isIndoor = input.nextBoolean();

                Plant p = new Plant(pName, isIndoor);
                boolean isPot = input.nextBoolean();
                boolean isKettle = input.nextBoolean();

                if (!isIndoor) {
                    p.setType(input.next());
                }
                PurchaseOrder order = new PurchaseOrder(Fn + " " + Ln, Phone, age, email, p, Gift, isPot, isKettle);

                allOrderss.add(order);
            }

        } catch (FileNotFoundException ex) {
            System.out.println("File was not found");
        } catch (NoSuchElementException ex) {
            System.out.println("Data error");
        }

    }

    public static void close() {

        outputReservation.close();

    }

    public static void addOrder() {

        outputReservation.print(Order.getName() + " " + Order.getPhone() + " " + Order.getEmail() + " " + Order.getAge()
                + " " + Order.getGift() + " " + Order.getPlant().getName() + " " + Order.getPlant().isIndoor() + " " + Order.isPot() + " " + Order.isKettle());
        if (!Order.getPlant().isIndoor()) {
            outputReservation.println( " " + Order.getPlant().getType());
        } else {
            outputReservation.println();
        }

        outputReservation.flush();
        allOrderss.add(Order);

    }

}
