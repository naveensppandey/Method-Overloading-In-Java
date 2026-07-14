package com.MathodOverloading.Demo;

public class SearchProduct {
	public void search(String productname) {
		System.out.println("Searching by product name");
	}
	public void search(String productname, String brand) {
		System.out.println("Search by product and brand");
	}
	public void search(String productname, String brand, int price) {
		System.out.println("Search by product, brand and price");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SearchProduct s = new SearchProduct();
		s.search("Laptop");
		s.search("Laptop","Macbook");
		s.search("Laptop","Macbook",60000);
	}

}
