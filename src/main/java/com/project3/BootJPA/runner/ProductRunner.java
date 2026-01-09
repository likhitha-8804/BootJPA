package com.project3.BootJPA.runner;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.project3.BootJPA.model.Product;
import com.project3.BootJPA.repository.ProductRepository;
@Component
public class ProductRunner implements CommandLineRunner {
	@Autowired
	ProductRepository prepo;

	@Override
	public void run(String... args) throws Exception {
		//Insert Records -> save(obj)
		prepo.save(new Product(101L,"Laptop","I7_512SDD_16RAM",69999.98));
		prepo.save(new Product(102L,"Mobile","16RAM_256SSD",59999.98));
		prepo.save(new Product(103L,"Camera","100 px",29999.98));
		prepo.save(new Product(104L,"Television","4k Resulution",89999.98));
		
		prepo.saveAll(List.of(
				new Product(105L,"Smart Watch","Watch",5999.999),
				new Product(106L,"Ear Buds","Buds",6666.999)));
		
		List<Product> ll=prepo.findAll();
		ll.forEach(System.out::println);
		
		Boolean pid=prepo.existsById(102L);
		
		System.out.println(pid);
		Optional<Product> op=prepo.findById(106L);
		if(op.isPresent()) {
			Product p=op.get();
			System.out.println(p.getProductId());
			System.out.println(p.getProuctName());
			System.out.println(p.getProductDescription());
			System.out.println(p.getProductCost());
		}else {
			System.out.println("No Record Found");
		}
		Iterable<Product> ii=prepo.findAllById(Arrays.asList(102L,103L,105L,106L));
		Iterator<Product> li=ii.iterator();
	    while(li.hasNext()) {
	        Product p=li.next();
	        System.out.println(p);     
	}
	//Delete By Id
	prepo.deleteById(102L);

	
		
	

	}

}
