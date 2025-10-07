package Workbook_3;

import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String[] quotes = new String[10];
        quotes[0] = "The only way to do great work is to love what you do. – Steve Jobs";
        quotes[1] = "In the middle of difficulty lies opportunity. – Albert Einstein";
        quotes[2] = "Success is not final, failure is not fatal: it is the courage to continue that counts. – Winston Churchill";
        quotes[3] = "Don’t watch the clock; do what it does. Keep going. – Sam Levenson";
        quotes[4] = "You miss 100% of the shots you don’t take. – Wayne Gretzky";
        quotes[5] = "Whether you think you can or you think you can’t, you’re right. – Henry Ford";
        quotes[6] = "The best way to predict the future is to create it. – Peter Drucker";
        quotes[7] = "Hard times don’t create heroes. It is during the hard times when the ‘hero’ within us is revealed. – Bob Riley";
        quotes[8] = "Act as if what you do makes a difference. It does. – William James";
        quotes[9] = "It always seems impossible until it’s done. – Nelson Mandela";

        for (int x = 0; x < quotes.length; x++) {
            System.out.println();
            System.out.println((x + 1) + ". " + quotes[x]);
        }

        try {
            System.out.println();
            System.out.print("Please select your favorite quote from  the list above (1-10) :");
            int x = scan.nextInt();

            System.out.println("Your favorite quote is: " + quotes[x - 1]);

        } catch (Exception e) {
            System.out.println("You've selected a number that is not on the list" + e.getMessage());

        }
    }
}