package Potion_Maker;

import java.util.List;

public class Potion {
 
	private String name;
	private List<String> ingredients;
	private int magicScore;
	
	public Potion() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Potion(String name, List<String> ingredients, int magicScore) {
		super();
		this.name = name;
		this.ingredients = ingredients;
		this.magicScore = magicScore;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<String> getIngredients() {
		return ingredients;
	}
	public void setIngredients(List<String> ingredients) {
		this.ingredients = ingredients;
	}
	public int getMagicScore() {
		return magicScore;
	}
	public void setMagicScore(int magicScore) {
		this.magicScore = magicScore;
	}
	@Override
	public String toString() {
		return "Potion [name=" + name + ", ingredients=" + ingredients + ", magicScore=" + magicScore + "]";
	}
	
	
}
