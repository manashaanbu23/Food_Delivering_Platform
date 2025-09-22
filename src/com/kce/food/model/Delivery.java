package com.kce.food.model;

public class Delivery {
	String id; 
	Order order; 
	public String status;
	public Delivery(String id, Order order) { 
		this.id = id;
		this.order = order;
		this.status = "PENDING";
		}
	public void updateStatus(String string) {
		// TODO Auto-generated method stub
		
	}
}
