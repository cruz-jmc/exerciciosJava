package roomRent;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("How many rooms will be rented? ");
        int numberOfRooms = sc.nextInt();

        Rent[] vect = new Rent[10];
        String[] names = new String[numberOfRooms];
        String[] emails = new String[numberOfRooms];

        for (int i = 0; i<numberOfRooms; i++) {
            System.out.println("Rent #" + (i+1) + ":");
            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.next();
            System.out.print("Room: ");
            int roomNumber = sc.nextInt();

            Rent rent = new Rent(name, email);

            vect[roomNumber] = rent;
        }

        System.out.println();
        System.out.println("Busy ro0ms:");
         for (int i = 0; i<10; i++) {
             if (vect[i] != null) {
                 System.out.println(i + ": " + vect[i]);
             }
         }


    }
}