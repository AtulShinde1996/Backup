package candy_shop;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class CandyShop {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Map<String, Integer> candys = new LinkedHashMap();
		candys.put("Chocolate", 2);
		candys.put("Gummy Bears", 1);
		candys.put("Lollipops", 3);

		totalBill(candys, sc);
		sc.close();
	}

	public static void totalBill(Map<String, Integer> candys, Scanner sc) {
		System.out.println("Welcome to Sweet Treats Candy Shop!");
		// candys.forEach((k,v)->{
		int totalprice = 0;
		System.out.println("How many chocolates would you like?");
		Integer chocolateperpice = candys.get("Chocolate");
		int chocoprice = sc.nextInt();
		totalprice += chocoprice * chocolateperpice;
		System.out.println("How many Gummy Bears would you like?");
		Integer gumyperpice = candys.get("Gummy Bears");
		int gumCost = sc.nextInt();
		totalprice += gumCost * gumyperpice;
		System.out.println("How many Lollipops3 would you like?");
		Integer Lollipopsperpice = candys.get("Lollipops");
		int Lollipopsprice = sc.nextInt();
		totalprice += Lollipopsprice * Lollipopsperpice;
		System.out.println("total price......" + totalprice+" Rupiess");
		// });
		System.out.println("Thank you for shopping with us!");

	}
	
	
	// optimse the code
	 public static void totalBillCandy(Map<String, Integer> candies, Scanner sc) {
	        System.out.println("Welcome to Sweet Treats Candy Shop!");

	        int totalPrice = 0;

	        // Loop through each candy entry
	        for (Map.Entry<String, Integer> entry : candies.entrySet()) {
	            String candyName = entry.getKey();
	            int candyPrice = entry.getValue();

	            System.out.print("How many " + candyName + "s would you like? ");
	            int quantity = sc.nextInt();

	            totalPrice += quantity * candyPrice;
	        }

	        System.out.println("\nYour total bill is: " + totalPrice + " Rupees");
	        System.out.println("Thank you for shopping with us!");
	    }
}
