package com.kce.food.model;

public class MenuItem {
	public String id;
	String name;
	double price;
	boolean available;
	public MenuItem(String id, String name, double price, boolean available) {
	this.id = id;
	this.name = name;
	this.price = price; 
	this.available = available;
	}
	public String toString() {
	return id + ". " + name + " - Rs." + price + (available ? " (Available)" : " (Unavailable)");
	}
}
