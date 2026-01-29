package Potion_Maker;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Potion_Makers_Assistant {
	 static List<Potion> potionList=new ArrayList<>();
	static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) {
		int choise;
		do {
			System.out.println("=== Potion Maker’s Assistant ===");
			PotionBook book=new PotionBook();
			//List<Potion> potionList=new ArrayList<>();
			System.out.println("1. Add a new potion\r\n"
					+ "2. View all potions\r\n"
					+ "3. Find a potion\r\n"
					+ "4. Exit");
			System.out.println("Enter your choice :");
			 choise = sc.nextInt();
			switch (choise) {
			case 1:
				addPotion();
				break;
			case 2:
				listOfPotions();
			case 3:
				findByPotionName();
			case 4:
				System.out.println("Invalid");
			default:
				break;
			}
		} while (choise!=4);
	}
	
	
	public  static void addPotion() {
		try {
			System.out.println("--------------");
			System.out.println("Enter potion name :"+sc.next());
			System.out.println("Enter ingredients (comma separated) :"+sc.next());
			System.out.println("Potion added! Magic score :"+sc.nextInt());
			String[] ingredientslist = sc.next().split(",");
			ArrayList<String> commsepratedIngredent = new ArrayList<>();
			for(String s:ingredientslist) {
				commsepratedIngredent.add(s.trim());
			}
			Potion potion=new Potion();
			potion.setName(sc.next());
			potion.setIngredients(commsepratedIngredent);
			potion.setMagicScore(sc.nextInt());
			
			potionList.add(potion);
			System.out.println("Potion add successfully");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void findByPotionName() {
		System.out.println("Enter potion name :");
		String potionName = sc.nextLine();
		boolean anyMatch = potionList.stream().anyMatch(s->s.getName().equals(potionName));
		if(anyMatch==true) {
			potionList.stream().forEach(System.out::println);
		}
	}
	
	
	// optimum code using java 8
	/*
	 * public static void findByPotionName() {
    System.out.print("Enter potion name: ");
    String name = sc.next(); // read input once

    potionList.stream()
        .filter(p -> p.getName().equalsIgnoreCase(name))
        .findFirst()
        .ifPresentOrElse(
            System.out::println,
            () -> System.out.println("No potion found with that name.")
        );
}

	 */
	public  static void listOfPotions() {
		potionList.stream().forEach(s->System.out.println(s));
	}
	

}
