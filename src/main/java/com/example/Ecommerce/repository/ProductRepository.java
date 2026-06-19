package com.example.Ecommerce.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ecommerce.entity.*;


public interface ProductRepository extends JpaRepository<Product,Integer> {
	
	

}


/*
OBJECT CREATION HAPPENS IN 2 PLACES

1) CREATE FLOW (User submits form)
   Controller/Service creates:
   new Product(name, price, quantity, category)

2) READ FLOW (Fetch from DB)
   Hibernate creates:
   new Product()

   Then fills it using:
   setId(...)
   setName(...)
   setPrice(...)

MEMORY TRICK:

Creating new data?
-> Our code(by user) creates the object.

Reading existing data?
-> Hibernate creates the object.

SETTER = Put data INTO object
GETTER = Read data FROM object
*/