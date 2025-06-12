package com.techelevator;

import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;

public class Application {

	private final Scanner scanner = new Scanner(System.in);
	private Logger logger;
	private List<Product> productList;

	public Application(){
		logger = new Logger("file.txt");
	}

	public static void main(String[] args) {
		System.out.println("Hello World!");
	}
	
	public void run(){
		productList = loadFile(); //loads csv file
		printMainMenu();

	}
	public List<Product> loadFile(){

	}


}
