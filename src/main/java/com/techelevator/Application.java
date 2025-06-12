package com.techelevator;

import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;

public class Application {

	private final Scanner userInput = new Scanner(System.in);
	private Logger logger;
	private List<Product> productList;



//	public Application(){
//		logger = new Logger("file.txt");
//	}

	public static void main(String[] args) {

		Scanner userInput = new Scanner(System.in);
		boolean exit = false;

		System.out.println("----- Welcome to the Media Machine! -----");
		System.out.println("-----------------------------------------");



		while (!exit) {
			mainMenu();
			String input = userInput.nextLine();

			int choice = Integer.parseInt(input);

			switch (choice) {
				case 1:
					productMenu();
					break;
				case 2:

					break;
				case 3:

					break;
				default:  // final else - if you didn't type 1, 2, 3, or 4
					System.out.println("Invalid entry!");

			}
		}
	}

	public static void mainMenu(){
		System.out.println("--------------- Main Menu ---------------");
		System.out.println("(1) Display Media Items");
		System.out.println("(2) Purchase");
		System.out.println("(3) Exit");
		System.out.print("Enter choice: ");
	}

	public static void productMenu() {
		System.out.println("(A) Books");
		System.out.println("(B) Movies");
		System.out.println("(C) Albums");
		System.out.println("(D) Video Games");
		System.out.println("(E) Audio Books");
		System.out.println("(F) Return all");
		System.out.print("Enter choice: ");
	}
	
//	public void run(){
//		productList = loadFile(); //loads csv file
//		//printMainMenu();
//
//	}
//	public List<Product> loadFile(){
//
//	}


}
