package dollarConverter;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("What's the dollar price? ");
        double dollarPrice = sc.nextDouble();
        System.out.print("How many dollars will be bought? ");
        double boughtDollars = sc.nextDouble();

        System.out.printf("Amount to paid in reais = %.2f%n", CurrencyConverter.conversao(dollarPrice, boughtDollars));
    }
}