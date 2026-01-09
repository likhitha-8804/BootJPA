package com.project3.BootJPA.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Component
@Entity
@Table(name="product_table")
public class Product {
	@Id
	@Column(name= "product_id")
	private Long productId;
	@Column(name= "product_name")
	private String prouctName;
	@Column(name= "product_description")
	private String productDescription;
	@Column(name= "product_cost")
	private Double productCost;
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Product(Long productId, String prouctName, String productDescription, Double productCost) {
		super();
		this.productId = productId;
		this.prouctName = prouctName;
		this.productDescription = productDescription;
		this.productCost = productCost;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public String getProuctName() {
		return prouctName;
	}
	public void setProuctName(String prouctName) {
		this.prouctName = prouctName;
	}
	public String getProductDescription() {
		return productDescription;
	}
	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}
	public Double getProductCost() {
		return productCost;
	}
	public void setProductCost(Double productCost) {
		this.productCost = productCost;
	}
	@Override
	public String toString() {
		return "Product [productId=" + productId + ", prouctName=" + prouctName + ", productDescription="
				+ productDescription + ", productCost=" + productCost + "]";
	}
	
	

}
