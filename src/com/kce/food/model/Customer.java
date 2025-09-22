package com.kce.food.model;

public class Customer {
	String id;
	String name;
	Cart cart;
	public Customer(String id, String name) { 
		this.id = id;
		this.name = name;
		}
	public Cart createCart() {
		this.cart = new Cart(); 
		return this.cart;
		}
	public Cart getCart() { 
		return cart; 
		}
	@Override public String toString() { 
		return name + " (" + id + ")";
		}
    }


