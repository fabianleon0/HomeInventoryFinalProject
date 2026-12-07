/*
 * Home Inventory Program (Main)
 * By Fabian Leon
 * 12/6/26
 */
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;

public class Main {

	public static void main(String[] args) {
		
		// Create home 
		try {
			
			Home home = new Home(2200, "22344 Code Street", "Clarksburg", "MD", 20855, "Colonial", "available");
			
			System.out.println("Original Home Info");
			
			String[] homeInfo = home.listHome();
			
			for (int i = 0; i < homeInfo.length; i++) {
				
				System.out.println(homeInfo[i]);
				
			}
			
		// Delete home 
			
			System.out.println(home.deleteHome("Colonial", "22344 Code Street", 20855));
			
		// Create new home 
			
			System.out.println(home.createHome(6500, "8855 Big House Road", "Gaithersburg", "MD", 25899, "Ranch", "available"));
			
			System.out.println();
			System.out.println("New Home Info");
			
			homeInfo = home.listHome();
			
			for (int i = 0; i < homeInfo.length; i++) {
				
				System.out.println(homeInfo[i]);
				
			}
			
			//Update sale status
			
			System.out.println();
			
			System.out.println(home.updateHome(6500, "8855 Big House Road", "Gaithersburg", "MD", 25899, "Ranch", "under contract"));
			
			System.out.println("Updated Home Information");
			
			homeInfo = home.listHome();
			
			for (int i = 0; i < homeInfo.length; i++) {
				
				System.out.println(homeInfo[i]);
				
			}
			
			
			//User to print info to file


			Scanner scnr = new Scanner(System.in);
			
			System.out.println();
			System.out.println("Print the home info to a file? (Y/N)");
			
			String response = scnr.nextLine();
			
			if (response.equalsIgnoreCase("Y")) {
				
				File folder = new File("C:\\Temp");
				folder.mkdirs();
				
				PrintWriter writer = new PrintWriter("C:\\Temp\\Home.txt");
				
			for (int i = 0; i < homeInfo.length; i++) {
				
				writer.println(homeInfo[i]);
				
			}
			
			writer.close();
			
			System.out.println("File printed to C:\\Temp\\Home.txt");
			
			} else if (response.equalsIgnoreCase("N")) {
				
				System.out.println("File will not be printed");
				
			} else {
				
				System.out.println("Invalid response");
			
			}	
			
			scnr.close();
			
			
		} catch (Exception e) {
			
			System.out.println("Program fail: " + e.getMessage());
			
		}

	}

}
