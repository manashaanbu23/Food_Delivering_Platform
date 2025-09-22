package com.kce.food.model;

public class CartItem {
	MenuItem item; 
	int quantity;
	CartItem(MenuItem item, int quantity) {
		this.item = item; 
		this.quantity = quantity;
		}
}
