package com.example.Ecommerce.entity;

import jakarta.persistence.*;

@Entity
public class Product {  // class is a table of the db we created in mysql and every object is row in the db.

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private double price;
	private String category;
	private int quantity;
	private String name;
	
	public Product(){
		
		//JPA internally does Product p = new Product() , so for this we need this no argument constructor.
		
	}
	
	public Product(double price , String category, int quantity, String name) {
		
/*There are two types of object creation , first one is by the user via JPA 
 * like entering a form of data in frontend , 
 * for this type we use the parameterized constructor and second one is internal object 
 * created by JPA while trying to retrieve data from DB,for this we need non-parameter constructor.
 *  when controller calls service and service calls the findbyId method using the repo object , the jpa creates new object internally
 *   and
 *  does setId, setName etc 
 *  before returning it repository then to service then to controller*/
	}

	//getters are used when user wants to see data , setters are used when user wants to update data.
	
	
	
	/*
	JPA does NOT get Product objects from the database.

	Database only returns raw row data:

	id=1
	name=Mouse

	Hibernate first creates an EMPTY object using:

	Product p = new Product();

	Then uses setters to put DB values INTO the object:

	p.setId(1);
	p.setName("Mouse");

	Finally it returns the populated Product object.

	Remember:
	Setter -> Put data INTO object
	Getter -> Read data FROM object

	Common confusion:
	"Why not use getId()?"
	Because the object is empty when it is first created.
	Hibernate must use setters first, then our code can use getters later.
	*/
	
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
	
}
