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

	public static void main(String[] args) throws FileNotFoundException {

		Application app = new Application();
		app.run();
	}

	public void run() throws FileNotFoundException {
//		Scanner userInput = new Scanner(System.in);
		boolean exit = false;
		boolean exitProductMenu = false;
		Inventory inventory = new Inventory();
		productList = inventory.createProductList();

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
							for (Product prod: productList){
								if (prod.getType().equals("BOOK")){
									System.out.println(prod);
								}
							}
							exitProductMenu = true;
						} else if (productChoice.equals("B")) {
							for (Product prod: productList){
								if (prod.getType().equals("MOVIE")){
									System.out.println(prod);
								}
							}
							exitProductMenu = true;
						} else if (productChoice.equals("C")){
							for (Product prod: productList){
								if (prod.getType().equals("ALBUM")){
									System.out.println(prod);
								}
							}
							exitProductMenu = true;
						} else if (productChoice.equals("D")){
							for (Product prod: productList){
								if (prod.getType().equals("VIDEOGAME")){
									System.out.println(prod);
								}
							}
							exitProductMenu = true;
						} else if (productChoice.equals("E")) {
							for (Product prod: productList){
								if (prod.getType().equals("AUDIOBOOK")){
									System.out.println(prod);
								}
							}
							exitProductMenu = true;
						} else if (productChoice.equals("F")){
							exitProductMenu = true;
						}
					}
					exit = true;
					break;
				case 2:
					//add stuff here
					//this will be where we put the Money menu I think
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



















// Money Manager class goes here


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
