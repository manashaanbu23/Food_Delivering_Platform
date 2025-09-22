package com.kce.food.main;
import com.kce.food.model.*;
import java.util.*;
public class MainApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Restaurant> restaurants = new ArrayList<>();
		Restaurant r1 = new Restaurant("R1", "Tasty Bites");
		r1.addMenuItem(new MenuItem("M1","Burger",120,true));
		r1.addMenuItem(new MenuItem("M2","Pizza",250,true));
		restaurants.add(r1);
		Restaurant r2 = new Restaurant("R2", "Spicy Treats");
		r2.addMenuItem(new MenuItem("M3","Paneer Tikka",180,true));
		r2.addMenuItem(new MenuItem("M4","Veg Biryani",200,true));
		restaurants.add(r2);
		Restaurant r3 = new Restaurant("R3", "Sweet Delights");
		r3.addMenuItem(new MenuItem("M5","Gulab Jamun",90,true));
		r3.addMenuItem(new MenuItem("M6","Rasmalai",120,true));
		restaurants.add(r3);
		System.out.println("Welcome to Food Delivery App!");
		System.out.println("Available Restaurants:");
		for (Restaurant r : restaurants) System.out.println(r.id + ". " + r.name);
		System.out.print("Enter your name: ");
		String cname = sc.nextLine();
		Customer customer = new Customer("C1", cname);
		customer.createCart();
		System.out.print("Choose Restaurant ID: ");
		String rid = sc.nextLine();
		Restaurant chosen = null;
		for (Restaurant r : restaurants) if (r.id.equals(rid)) chosen = r;
		if (chosen == null) { System.out.println("Invalid Restaurant ID"); sc.close(); return; }
		System.out.println("Menu:");
		for (MenuItem m : chosen.menu) System.out.println(m);
		System.out.print("Enter MenuItem ID to add to cart: ");
		String mid = sc.nextLine();
		MenuItem selected = null;
		for (MenuItem m : chosen.menu) if (m.id.equals(mid)) selected = m;
		if (selected == null) { System.out.println("Invalid Menu Item"); sc.close(); return; }
		System.out.print("Enter quantity: ");
		int qty = Integer.parseInt(sc.nextLine());
		customer.getCart().addItem(selected, qty);
		System.out.println("\nCustomer: " + customer);
		System.out.println("Cart Total: Rs." + customer.getCart().getTotal());
		if (customer.getCart().isEmpty()) { System.out.println("Cart is empty. Exiting."); sc.close(); return; }
		Order order = new Order("O1", customer.getCart().getItems());
		order.paymentStatus = "SUCCESS";
		System.out.println("\nOrder placed successfully!");
		System.out.println("Order ID: " + order.id + " Total: Rs." + order.total);
		Delivery delivery = new Delivery("D1", order);
		if(order.paymentStatus.equals("SUCCESS")) {
		    delivery.updateStatus("DISPATCHED"); 
		    System.out.println("\nOrder Payment Successful. Delivery Status: " + delivery.status);
		    System.out.println("Delivery Status:Completed");
		}

		}
}
