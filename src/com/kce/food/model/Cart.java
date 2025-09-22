package com.kce.food.model;
import java.util.ArrayList;
import java.util.List;
public class Cart {
	ArrayList<CartItem> items = new ArrayList<>();
	public void addItem(MenuItem item, int qty) {
	if (!item.available) {
	System.out.println("Cannot add unavailable item: " + item.name);
	return;
	}
	for (CartItem ci : items) {
	if (ci.item.id.equals(item.id)) {
		ci.quantity += qty; return; 
		}
	}
	items.add(new CartItem(item, qty));
	}
	public double getTotal() {
	double sum = 0;
	for (CartItem ci : items)
		sum += ci.item.price * ci.quantity;
	return sum;
	}
	public boolean isEmpty() { 
		return items.isEmpty();
		}
	public List<CartItem> getItems() {
		return items; 
		}
}
