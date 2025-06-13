package com.techelevator;

import java.util.Scanner;
import java.util.Set;

public class MoneyManger {
    public static void main(String[] args) {
        double currentWallet = 2.00;
        boolean isDone = false;
        double catcherInTheRye = 9.54;

        Scanner input = null;
        while (!isDone) {
            System.out.println("Please Select the Amount of money you want to feed: ");
            System.out.println("(int) 1, 5, 10, 20, or 50: ");
            input = new Scanner(System.in);
            String userInput = input.nextLine();
            // Checking to make sure things are chill
            //Commenting Out
            //System.out.println("(Checked moment) you entered: " + userInput);

            //Parsing userInputs Strings into Ints
            Set<Integer> validAmounts = Set.of(1, 5, 10, 20, 50);
            int parsedUserInputString = Integer.parseInt(userInput);

            if (!validAmounts.contains(parsedUserInputString)) {
                System.out.println("Invalid Currency amount!");
                System.out.println("Please select a valid Currency amount");
                System.out.println("Insert either 1, 5, 10, 20, 50");
            } else {
                currentWallet += parsedUserInputString;
                System.out.println("**********************************");
                System.out.println("your wallet now has: $" + currentWallet);
                System.out.println("**********************************");
                System.out.println("Would you like to add More Money? Y/N");
                userInput = input.nextLine();
                //This is where we passed in a new method from Below
                //
                doYouWantMore(userInput);

                //This needs to be all done
                isDone = true;
            }
        }

        System.out.println("**********************************");
        System.out.println("Do you want to Buy a book?: Y/N");
        String userInput = input.nextLine();
        if (userInput.contains("Y") || userInput.contains("y")) {
            currentWallet = (currentWallet - catcherInTheRye);
            // Prints List (In a perfect world)
            System.out.println("After Buying a book your balance after buy a book is: " + currentWallet);
        }
        if (userInput.contains("N") || userInput.contains("n")) {
            System.out.println("Going Back to Main Menu");
        }

        System.out.println("**********************************");
        System.out.println("Would you like your change? Y/N");
        userInput = input.nextLine();
        if (userInput.contains("Y") || userInput.contains("y")) {
            System.out.println("Current wallet amount before computation: " + currentWallet);
            int dollars = 0;
            int quarters = 0;
            int dimes = 0;
            int nickels = 0;
            int pennies = 0;
            boolean computation = false;

            while (!computation) {
                if( currentWallet > 0){
                dollars = (int) (currentWallet / 1);
                currentWallet -= dollars;
            }
                if(currentWallet > 0) {
                    quarters = (int) (currentWallet / 0.25);
                    currentWallet -= (quarters * 0.25);
                    computation = true;
                }





//            else if (currentWallet > 0) {
//                quarters = (int) (currentWallet / 0.25);
//                currentWallet -= quarters;
//            }
//            else if (currentWallet > 0) {
//                dimes = (int) (currentWallet / 0.10);
//                currentWallet -= dimes;
//            }
//           else if (currentWallet > 0) {
//                nickels = (int) (currentWallet / 0.05);
//                currentWallet -= nickels;
//            }
//           else if (currentWallet > 0) {
//                pennies = (int) (currentWallet / 0.01);
//                currentWallet -= pennies;
//            }
//            computation = true;
            System.out.println("Current Wallet is: " + currentWallet);
            System.out.println("your changes is: \n" + "Dollars: " + dollars + "\nQuarters: " + quarters);

        }

            // Prints List (In a perfect world)
            System.out.println("After Buying a book your balance after buy a book is: " + currentWallet);
        }
        if (userInput.contains("N") || userInput.contains("n")) {
            System.out.println("Thank you for donation /n Our Ceo's need more bonuses");
        }




    }


    // 1) Feeding Money in
            // a) adding in valid amount
            // b) are you done? (Y/N)
            // c) Valid entrees only
            // d) are you done? (Y/N)
            // e) would like to purchase an item (Y/N)?

    // 2) Pulling up Inventory with Prices
            // a) would like to purchase an item?
                // b) select Item type
                // c) select item title

    // 3) Purchasing Items
                //would you like to purchase this item (Y/N)

    //  (Yes)
                // a)Subtract $ from wallet
                // b) Print remaining money
                // c)"Enjoy your Item!"
    //   (No)
                // a) are you done? (Y/N)
                // b) Go to item Screen


    // 4) Done with Purchases
            // a) are you done? (Y/N)

    // (Yes)
            // a) Print thank you for shopping with us!

    // (No)
            // a) main menu



    public static void doYouWantMore(String userInput){
        boolean done = false;
        while (!done){
            if (userInput.contains("Y") || userInput.contains("y")) {
                System.out.println("Standby");
                done = true;
            }
            else if (userInput.contains("N") || userInput.contains("n")) {
                System.out.println("Done Adding money");
                done = true;
            }
        }
    }
}
