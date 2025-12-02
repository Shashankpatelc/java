import java.util.Scanner;

public class user_input {
    public static void main(String[] args) {
        System.out.println("Enter the number ");
        Scanner s = new Scanner(System.in); // Create the scanner Object
        int a = s.nextInt();    // Integre Input 
        System.out.println("a = "+a);   // Output
        s.close(); // close the Scanner object
    }
}
