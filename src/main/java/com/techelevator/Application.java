package com.techelevator;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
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
		boolean exitProductMenu = false;

		System.out.println("----- Welcome to the Media Machine! -----");
		System.out.println("-----------------------------------------");



		while (!exit) {
			mainMenu();
			String input = userInput.nextLine();
			int choice = Integer.parseInt(input);

			switch (choice) {
				case 1:
					productMenu();
					String productChoice = userInput.nextLine();
					while (!exitProductMenu){
						if(productChoice.equals("A")){
							System.out.println("book list");
							break;
						} else if (productChoice.equals("B")) {
							System.out.println("movie list");
							break;
						} else if (productChoice.equals("C")){
							System.out.println("album List");
							break;
						} else if (productChoice.equals("D")){
							System.out.println("videosgames list");
							break;
						} else if (productChoice.equals("E")) {
							System.out.println("Audiobooks");
							break;
						} else if (productChoice.equals("F")){
							exitProductMenu = true;
						}
					}
					exit = true;
					break;
				case 2:
					//add stuff here
					break;
				case 3:
					exit = true;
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

	public  void fillingTheEmptyArrayWithContent() throws FileNotFoundException {
		List<Product> ProductList = new ArrayList<>();
		File file = new File("mediaInput.csv");
		Scanner fileInput = new Scanner(file);
		while (fileInput.hasNextLine()){
			String line = fileInput.nextLine();
			String[] parts = line.split(",");
			String type = parts[0];
			String title = parts[1];
			int year = Integer.parseInt(parts[2]);
			String Genre = parts[3];
			String UniqueID = parts[4];
			BigDecimal price = new BigDecimal(parts[5]);


			int numberOfCopies = Integer.parseInt(parts[9]);


		}

	}


//	public void run(){
//		productList = loadFile(); //loads csv file
//		//printMainMenu();
//
//	}
//	public List<Product> loadFile(){
//		File productList = new File(mediaInput.csv);
//
//	}


}
