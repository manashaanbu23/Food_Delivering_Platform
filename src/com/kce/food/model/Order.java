package com.kce.food.model;
import java.util.ArrayList;
import java.util.List;
public class Order {
	public String id; List<CartItem> items;
	double subtotal;
	public double total;
	public String paymentStatus;
	public Order(String id, List<CartItem> items) {
	this.id = id; 
	this.items = new ArrayList<>(items);
	subtotal = 0; 
	for (CartItem ci : items)
		subtotal += ci.item.price * ci.quantity;
	double tax = subtotal * 0.05; 
	double fees = 20;
	total = subtotal + tax + fees; 
	paymentStatus = "PENDING";
	}
}
