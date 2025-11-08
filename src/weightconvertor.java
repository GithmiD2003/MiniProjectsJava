import java.util.Scanner;

public class weightconvertor {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        double weight;
        double newweight;
        int choice;

        System.out.println(".....Weight Converter.....");
        System.out.println("1: grams to kgs");
        System.out.println("2: kgs to grams");

        System.out.print("Choose: ");
        choice = scanner.nextInt();

        if(choice == 1){
            System.out.println("Enter the weight: ");
            weight = scanner.nextDouble();

            newweight = weight/1000;

            System.out.printf("New weight is %.2f kg",newweight);

        }else if(choice == 2){
            System.out.println("Enter the weight: ");
            weight = scanner.nextDouble();

            newweight = weight*1000;

            System.out.printf("New weight is %.2f g",newweight);

        }else{
            System.out.println("Invalid choice :(");
        }

        scanner.close();
    }
}
