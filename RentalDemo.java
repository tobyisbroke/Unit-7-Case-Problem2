import java.util.Scanner;

public class RentalDemo
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        Rental rental1 = createRental(input, 1);
        Rental rental2 = createRental(input, 2);
        Rental rental3 = createRental(input, 3);

        System.out.println();
        displayRental(rental1);
        displayRental(rental2);
        displayRental(rental3);

        input.close();
    }

    public static Rental createRental(Scanner input, int number)
    {
        System.out.print("Enter contract number for rental " + number + ": ");
        String contractNumber = input.nextLine();
        System.out.print("Enter number of minutes for rental " + number + ": ");
        int minutes = input.nextInt();
        input.nextLine();
        Rental rental = new Rental(contractNumber, minutes);
        System.out.print("Enter contact phone number for rental " + number + ": ");
        rental.setPhoneNumber(input.nextLine());
        System.out.println();
        return rental;
    }

    public static void displayRental(Rental rental)
    {
        System.out.println("Contract number: " + rental.getContractNumber());
        System.out.println("Contact phone: " + rental.getPhoneNumber());
        System.out.println();
    }
}