package com.kce.food.model;
import java.util.ArrayList;
public class Restaurant {
	public String id; 
	public String name;
	public ArrayList<MenuItem> menu = new ArrayList<>();
	public Restaurant(String id, String name) { 
		this.id = id;
		this.name = name; 
		}
	public void addMenuItem(MenuItem m) {
		menu.add(m);
		}
}
