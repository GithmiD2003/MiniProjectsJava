import java.util.Scanner;

public class temperature {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double temp;
        double newTemp;
        String unit;

        System.out.println("Enter the temperature: ");
        temp=scanner.nextDouble();

        System.out.println("Convert to Celcius to Faranhite? ");
        unit=scanner.next().toUpperCase();

        System.out.println(temp);
        System.out.println(unit);

        newTemp = (unit.equals("C")) ? (temp -32) * 5/9 : (temp *5/9) +32;
        System.out.printf("%.1f°%s",newTemp,unit);

        scanner.close();
    }
}
