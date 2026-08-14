package calculatorStaticMember;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Radius: ");
        double radius = sc.nextDouble();

        double circumference = Calculator.circumference(radius);
        double volume = Calculator.volume(radius);

        System.out.printf("Circunference: %.2f%n", circumference);
        System.out.printf("volume: %.2f%n", volume);
        System.out.printf("PI value: %.2f%n", Calculator.PI);
    }
}